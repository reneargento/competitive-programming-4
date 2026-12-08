package chapter7.section2.c.circles.only;

import java.io.*;
import java.util.StringTokenizer;

/**
 * Created by Rene Argento on 06/12/2026.
 */
public class EstimatingTheAreaOfACircle {

    private static class Result {
        double trueArea;
        double experimentArea;

        public Result(double trueArea, double experimentArea) {
            this.trueArea = trueArea;
            this.experimentArea = experimentArea;
        }
    }

    public static void main(String[] args) throws IOException {
        FastReader.init();
        OutputWriter outputWriter = new OutputWriter(System.out);

        double radius = FastReader.nextDouble();
        int points = FastReader.nextInt();
        int pointsInCircle = FastReader.nextInt();

        while (radius != 0 || points != 0 || pointsInCircle != 0) {
            Result result = computeAreas(radius, points, pointsInCircle);
            outputWriter.printLine(result.trueArea + " " + result.experimentArea);

            radius = FastReader.nextDouble();
            points = FastReader.nextInt();
            pointsInCircle = FastReader.nextInt();
        }
        outputWriter.flush();
    }

    private static Result computeAreas(double radius, int points, int pointsInCircle) {
        double trueArea = Math.PI * radius * radius;
        double squareLength = 2 * radius;
        double squareArea = squareLength * squareLength;

        double pointsRatio = pointsInCircle / (double) points;
        double experimentArea = squareArea * pointsRatio;
        return new Result(trueArea, experimentArea);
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