package chapter7.section2.d.triangles.trigonometry;

import java.io.*;

/**
 * Created by Rene Argento on 25/12/2026.
 */
public class TroubleWithAPentagon {

    public static void main(String[] args) throws IOException {
        FastReader.init();
        OutputWriter outputWriter = new OutputWriter(System.out);

        String line = FastReader.getLine();
        while (line != null) {
            double pentagonSideLength = Double.parseDouble(line);
            double maximumSquareLength = computeMaximumSquareLength(pentagonSideLength);
            outputWriter.printLine(String.format("%.10f", maximumSquareLength));
            line = FastReader.getLine();
        }
        outputWriter.flush();
    }

    private static double computeMaximumSquareLength(double pentagonSideLength) {
        double pentagonAngles = 360 / 5.0;
        double remainingAngle = (pentagonAngles - 90) / 2;
        double otherAngle = 180 - pentagonAngles - remainingAngle;
        return (pentagonSideLength * Math.sin(Math.toRadians(pentagonAngles)) / Math.sin(Math.toRadians(otherAngle)));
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