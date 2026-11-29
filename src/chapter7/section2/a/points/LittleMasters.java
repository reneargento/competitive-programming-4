package chapter7.section2.a.points;

import java.io.*;
import java.util.StringTokenizer;

/**
 * Created by Rene Argento on 27/11/2026.
 */
public class LittleMasters {

    private static class Result {
        double shortestDistance;
        double longestDistance;

        public Result(double shortestDistance, double longestDistance) {
            this.shortestDistance = shortestDistance;
            this.longestDistance = longestDistance;
        }
    }

    public static void main(String[] args) throws IOException {
        FastReader.init();
        OutputWriter outputWriter = new OutputWriter(System.out);
        int tests = FastReader.nextInt();

        for (int t = 0; t < tests; t++) {
            int xCoordinate = FastReader.nextInt();
            int yCoordinate = FastReader.nextInt();
            int radius = FastReader.nextInt();

            Result distances = computeDistances(xCoordinate, yCoordinate, radius);
            outputWriter.printLine(String.format("%.2f %.2f", distances.shortestDistance, distances.longestDistance));
        }
        outputWriter.flush();
    }

    private static Result computeDistances(int xCoordinate, int yCoordinate, int radius) {
        double distanceFromCenter = distanceBetweenPoints(xCoordinate, yCoordinate, 0, 0);
        double shortestDistance = radius - distanceFromCenter;
        double longestDistance = radius + distanceFromCenter;
        return new Result(shortestDistance, longestDistance);
    }

    private static double distanceBetweenPoints(int x1, int y1, double x2, double y2) {
        return Math.sqrt(Math.pow(x1 - x2, 2) + Math.pow(y1 - y2, 2));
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