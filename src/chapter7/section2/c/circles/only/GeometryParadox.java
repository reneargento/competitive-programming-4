package chapter7.section2.c.circles.only;

import java.io.*;
import java.util.StringTokenizer;

/**
 * Created by Rene Argento on 13/12/2026.
 */
public class GeometryParadox {

    public static void main(String[] args) throws IOException {
        FastReader.init();
        OutputWriter outputWriter = new OutputWriter(System.out);
        int tests = FastReader.nextInt();

        for (int t = 0; t < tests; t++) {
            String[] data = FastReader.getLine().split(" ");
            if (data.length == 1) {
                double tangentLength = Double.parseDouble(data[0]);
                if (tangentLength < 0) {
                    outputWriter.printLine("Impossible.");
                } else {
                    double area = computeArea(tangentLength);
                    outputWriter.printLine(String.format("%.4f", area));
                }
            } else {
                double radius1 = Double.parseDouble(data[0]);
                double radius2 = Double.parseDouble(data[1]);
                if (radius1 < 0 || radius2 < 0) {
                    outputWriter.printLine("Impossible.");
                } else {
                    double area = computeArea(radius1, radius2);
                    outputWriter.printLine(String.format("%.4f", area));
                }
            }
        }
        outputWriter.flush();
    }

    private static double computeArea(double tangentLength) {
        return Math.PI * (tangentLength * tangentLength) / 8.0;
    }

    private static double computeArea(double radius1, double radius2) {
        double innerCircleArea1 = computeCircleArea(radius1);
        double innerCircleArea2 = computeCircleArea(radius2);
        double outerCircleArea = computeCircleArea(radius1 + radius2);
        return outerCircleArea - innerCircleArea1 - innerCircleArea2;
    }

    private static double computeCircleArea(double radius) {
        return Math.PI * radius * radius;
    }

    private static class FastReader {
        private static BufferedReader reader;
        private static StringTokenizer tokenizer;

        static void init() {
            reader = new BufferedReader(new InputStreamReader(System.in));
            tokenizer = new StringTokenizer("");
        }

        private static String next() throws IOException {
            while (!tokenizer.hasMoreTokens()) {
                tokenizer = new StringTokenizer(reader.readLine());
            }
            return tokenizer.nextToken();
        }

        private static int nextInt() throws IOException {
            return Integer.parseInt(next());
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