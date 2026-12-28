package chapter7.section2.d.triangles.trigonometry;

import java.io.*;
import java.util.StringTokenizer;

/**
 * Created by Rene Argento on 27/12/2026.
 */
public class TheAmazingHumanCannonball {

    public static void main(String[] args) throws IOException {
        FastReader.init();
        OutputWriter outputWriter = new OutputWriter(System.out);
        int tests = FastReader.nextInt();

        for (int t = 0; t < tests; t++) {
            double startVelocity = FastReader.nextDouble();
            double angleInDegrees = FastReader.nextDouble();
            double xDistance = FastReader.nextDouble();
            double height1 = FastReader.nextDouble();
            double height2 = FastReader.nextDouble();

            String result = checkSafety(startVelocity, angleInDegrees, xDistance, height1, height2);
            outputWriter.printLine(result);
        }
        outputWriter.flush();
    }

    private static String checkSafety(double startVelocity, double angleInDegrees, double xDistance, double height1,
                                      double height2) {
        double gravity = 9.81;
        double minimumHeight = height1 + 1;
        double maximumHeight = height2 - 1;
        double time = xDistance / (startVelocity * Math.cos(Math.toRadians(angleInDegrees)));
        double yCoordinate = startVelocity * time * Math.sin(Math.toRadians(angleInDegrees)) - 0.5 * gravity * (time * time);
        if (minimumHeight <= yCoordinate && yCoordinate <= maximumHeight) {
            return "Safe";
        } else {
            return "Not Safe";
        }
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

        private static double nextDouble() throws IOException {
            return Double.parseDouble(next());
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