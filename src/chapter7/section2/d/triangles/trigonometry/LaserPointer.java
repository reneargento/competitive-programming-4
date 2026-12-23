package chapter7.section2.d.triangles.trigonometry;

import java.io.*;
import java.util.StringTokenizer;

/**
 * Created by Rene Argento on 21/12/2026.
 */
public class LaserPointer {

    private static final double EPSILON = 1E-9;

    public static void main(String[] args) throws IOException {
        FastReader.init();
        OutputWriter outputWriter = new OutputWriter(System.out);
        int tests = FastReader.nextInt();

        for (int t = 0; t < tests; t++) {
            int length = FastReader.nextInt();
            int width = FastReader.nextInt();
            int angle = FastReader.nextInt();

            double distanceRatio = computeDistanceRatio(length, width, angle);
            outputWriter.printLine(String.format("%.3f", distanceRatio));
        }
        outputWriter.flush();
    }

    private static double computeDistanceRatio(int length, int width, int angle) {
        if (angle == 0) {
            return 1;
        }
        double hypotenuse = computeHypotenuseLengthGivenOppositeSide(width, angle);
        double halfBase = Math.sqrt(hypotenuse * hypotenuse - width * width);
        double halfTriangles = Math.floor(length / halfBase);
        double allHalfTrianglesLength = halfTriangles * halfBase;

        double lastLength = 0;
        if (Math.abs(length - allHalfTrianglesLength) > EPSILON) {
            lastLength = (length % halfBase);
        }
        double lastHeight = computeOppositeSideLengthGivenAdjacent(lastLength, angle);
        if (halfTriangles % 2 == 1) {
            lastHeight = width - lastHeight;
        }
        double lastHypotenuse = computeHypotenuseLengthGivenAdjacentSide(lastLength, angle);
        double totalLaserDistance = halfTriangles * hypotenuse + lastHypotenuse;
        double euclideanDistance = Math.sqrt(length * length + lastHeight * lastHeight);
        return totalLaserDistance / euclideanDistance;
    }

    private static double computeHypotenuseLengthGivenOppositeSide(double opposideSide, double angleInDegrees) {
        return opposideSide / Math.sin(Math.toRadians(angleInDegrees));
    }

    private static double computeHypotenuseLengthGivenAdjacentSide(double adjacentSide, double angleInDegrees) {
        return adjacentSide / Math.cos(Math.toRadians(angleInDegrees));
    }

    private static double computeOppositeSideLengthGivenAdjacent(double adjacentSide, double angleInDegrees) {
        return adjacentSide * Math.tan(Math.toRadians(angleInDegrees));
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