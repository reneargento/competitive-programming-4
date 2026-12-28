package chapter7.section2.d.triangles.trigonometry;

import java.io.*;
import java.util.StringTokenizer;

/**
 * Created by Rene Argento on 26/12/2026.
 */
public class Refraction {

    private static class Point {
        double x;
        double y;

        public Point(double x, double y) {
            this.x = x;
            this.y = y;
        }
    }

    public static void main(String[] args) throws IOException {
        FastReader.init();
        OutputWriter outputWriter = new OutputWriter(System.out);
        int tests = FastReader.nextInt();

        for (int t = 0; t < tests; t++) {
            int width = FastReader.nextInt();
            int height = FastReader.nextInt();
            int coinX = FastReader.nextInt();
            Point eye = new Point(FastReader.nextInt(), FastReader.nextInt());
            double refractiveIndex = FastReader.nextDouble();

            double result = computeMinimumDepth(width, height, coinX, eye, refractiveIndex);
            if (result == -1) {
                outputWriter.printLine("Impossible");
            } else {
                outputWriter.printLine(String.format("%.4f", result));
            }
        }
        outputWriter.flush();
    }

    private static double computeMinimumDepth(int width, int height, int coinX, Point eye, double refractiveIndex) {
        double eyeToBowlWidth = eye.x - width;
        double eyeToBowlHeight = eye.y - height;
        double eyeToBowlWidthSquared = eyeToBowlWidth * eyeToBowlWidth;
        double eyeToBowlHeightSquared = eyeToBowlHeight * eyeToBowlHeight;
        double distanceEyeToBowlCornerSquared = eyeToBowlWidthSquared + eyeToBowlHeightSquared;

        double crossProductCoinEyeBowlEye = eyeToBowlWidth * eye.y - eyeToBowlHeight * (eye.x - coinX);
        double lamba = (refractiveIndex * refractiveIndex) * distanceEyeToBowlCornerSquared - eyeToBowlWidthSquared;
        double a = (lamba - eyeToBowlHeightSquared) * eyeToBowlWidthSquared;
        double b = -2 * eyeToBowlWidth * lamba * crossProductCoinEyeBowlEye;
        double c = lamba * crossProductCoinEyeBowlEye * crossProductCoinEyeBowlEye;

        double[] h = solveQuadraticEquation(a, b, c);
        if (h == null) {
            return -1;
        } else {
            if (h[0] > height) {
                return -1;
            }
            return h[0];
        }
    }

    private static double[] solveQuadraticEquation(double a, double b, double c) {
        double delta = b * b - (4 * a * c);
        if (a == 0 || delta < 0) {
            // Not a quadratic equation
            return null;
        }
        double solution1 = (-b + Math.sqrt(delta)) / (2 * a);
        double solution2 = (-b - Math.sqrt(delta)) / (2 * a);
        return new double[] { solution1, solution2 };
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