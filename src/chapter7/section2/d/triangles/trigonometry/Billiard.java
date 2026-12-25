package chapter7.section2.d.triangles.trigonometry;

import java.io.*;
import java.util.StringTokenizer;

/**
 * Created by Rene Argento on 23/12/2026.
 */
public class Billiard {

    private static class Result {
        double angle;
        double initialVelocity;

        public Result(double angle, double initialVelocity) {
            this.angle = angle;
            this.initialVelocity = initialVelocity;
        }
    }

    public static void main(String[] args) throws IOException {
        FastReader.init();
        OutputWriter outputWriter = new OutputWriter(System.out);

        int horizontalSide = FastReader.nextInt();
        int verticalSide = FastReader.nextInt();
        int seconds = FastReader.nextInt();
        int verticalBounces = FastReader.nextInt();
        int horizontalBounces = FastReader.nextInt();

        while (horizontalSide != 0 || verticalSide != 0 || seconds != 0 || verticalBounces != 0 || horizontalBounces != 0) {
            Result result = computeInitialConditions(horizontalSide, verticalSide, seconds, verticalBounces, horizontalBounces);
            outputWriter.printLine(String.format("%.2f %.2f", result.angle, result.initialVelocity));

            horizontalSide = FastReader.nextInt();
            verticalSide = FastReader.nextInt();
            seconds = FastReader.nextInt();
            verticalBounces = FastReader.nextInt();
            horizontalBounces = FastReader.nextInt();
        }
        outputWriter.flush();
    }

    private static Result computeInitialConditions(int horizontalSide, int verticalSide, int seconds,
                                                   int verticalBounces, int horizontalBounces) {
        double totalHorizontalDistance = horizontalSide * verticalBounces;
        double totalVerticalDistance = verticalSide * horizontalBounces;
        double totalActualDistance = Math.sqrt(totalHorizontalDistance * totalHorizontalDistance
                + totalVerticalDistance * totalVerticalDistance);

        double angle = computeAngleGivenOppositeAdjacent(totalVerticalDistance, totalHorizontalDistance);
        double initialVelocity = totalActualDistance / seconds;
        return new Result(angle, initialVelocity);
    }

    private static double computeAngleGivenOppositeAdjacent(double oppositeSide, double adjacentSide) {
        return Math.toDegrees(Math.atan2(oppositeSide, adjacentSide));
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