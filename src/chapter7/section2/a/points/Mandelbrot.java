package chapter7.section2.a.points;

import java.io.*;

/**
 * Created by Rene Argento on 28/11/2026.
 */
public class Mandelbrot {

    private static class ComplexNumber {
        double x;
        double y;

        public ComplexNumber(double x, double y) {
            this.x = x;
            this.y = y;
        }
    }

    private static final double EPSILON = .00000000001;

    public static void main(String[] args) throws IOException {
        FastReader.init();
        OutputWriter outputWriter = new OutputWriter(System.out);

        String line = FastReader.getLine();
        int caseId = 1;
        while (line != null) {
            String[] data = line.split(" ");
            double x = Double.parseDouble(data[0]);
            double y = Double.parseDouble(data[1]);
            int maxIterations = Integer.parseInt(data[2]);

            String result = isInMandelbrotSet(x, y, maxIterations);
            outputWriter.printLine(String.format("Case %d: %s", caseId, result));
            caseId++;
            line = FastReader.getLine();
        }
        outputWriter.flush();
    }

    private static String isInMandelbrotSet(double x, double y, int maxIterations) {
        ComplexNumber number = new ComplexNumber(x, y);
        ComplexNumber current = new ComplexNumber(x, y);
        for (int i = 0; i < maxIterations; i++) {
            double modulusValue = Math.sqrt(current.x * current.x + current.y * current.y);
            if (modulusValue - 2 > EPSILON) {
                return "OUT";
            }
            current = computeNextIteration(current, number);
        }
        return "IN";
    }

    private static ComplexNumber computeNextIteration(ComplexNumber current, ComplexNumber number) {
        double nextX = current.x * current.x - current.y * current.y;
        double nextY = 2 * current.x * current.y;
        return new ComplexNumber(nextX + number.x, nextY + number.y);
    }

    private static class FastReader {
        private static BufferedReader reader;

        static void init() {
            reader = new BufferedReader(new InputStreamReader(System.in));
        }

        private static String getLine() throws IOException {
            return reader.readLine();
        }
    }

    private static class OutputWriter {
        private final PrintWriter writer;

        public OutputWriter(OutputStream outputStream) {
            writer = new PrintWriter(new BufferedWriter(new OutputStreamWriter(outputStream)));
        }

        public void print(Object... objects) {
            for (int i = 0; i < objects.length; i++) {
                if (i != 0) {
                    writer.print(' ');
                }
                writer.print(objects[i]);
            }
        }

        public void printLine(Object... objects) {
            print(objects);
            writer.println();
        }

        public void flush() {
            writer.flush();
        }
    }
}