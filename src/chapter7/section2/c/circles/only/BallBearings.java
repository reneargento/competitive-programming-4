package chapter7.section2.c.circles.only;

import java.io.*;
import java.util.StringTokenizer;

/**
 * Created by Rene Argento on 15/12/2026.
 */
public class BallBearings {

    public static void main(String[] args) throws IOException {
        FastReader.init();
        OutputWriter outputWriter = new OutputWriter(System.out);
        int tests = FastReader.nextInt();

        for (int t = 0; t < tests; t++) {
            double outerRingDiameter = FastReader.nextDouble();
            double ballDiameter = FastReader.nextDouble();
            double minimumSpace = FastReader.nextDouble();

            int maximumBalls = computeMaximumBalls(outerRingDiameter, ballDiameter, minimumSpace);
            outputWriter.printLine(maximumBalls);
        }
        outputWriter.flush();
    }

    private static int computeMaximumBalls(double outerRingDiameter, double ballDiameter, double minimumSpace) {
        double outerRingRadius = outerRingDiameter / 2.0;
        double ballRadius = ballDiameter / 2.0;
        double triangleSideLength = outerRingRadius - ballRadius;

        for (int numberOfBalls = 4; true; numberOfBalls++) {
            double angle = 360.0 / numberOfBalls;
            double ballCentersDistance = computeThirdSide(triangleSideLength, triangleSideLength, angle);
            double spaceBetweenBalls = ballCentersDistance - (2 * ballRadius);
            if (spaceBetweenBalls < minimumSpace) {
                return numberOfBalls - 1;
            }
        }
    }

    private static double computeThirdSide(double sideLength1, double sideLength2, double angle) {
        return Math.sqrt(sideLength1 * sideLength1 + sideLength2 * sideLength2
                - 2 * sideLength1 * sideLength2 * Math.cos(Math.toRadians(angle)));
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