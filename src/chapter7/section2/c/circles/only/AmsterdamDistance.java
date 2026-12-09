package chapter7.section2.c.circles.only;

import java.io.*;
import java.util.StringTokenizer;

/**
 * Created by Rene Argento on 07/12/2026.
 */
public class AmsterdamDistance {

    private static class Point {
        int x;
        int y;

        public Point(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    public static void main(String[] args) throws IOException {
        FastReader.init();
        OutputWriter outputWriter = new OutputWriter(System.out);

        int slices = FastReader.nextInt();
        int rings = FastReader.nextInt();
        double radius = FastReader.nextDouble();
        Point startCoordinate = new Point(FastReader.nextInt(), FastReader.nextInt());
        Point endCoordinate = new Point(FastReader.nextInt(), FastReader.nextInt());

        double shortestDistance = computeShortestDistance(slices, rings, radius, startCoordinate, endCoordinate);
        outputWriter.printLine(shortestDistance);
        outputWriter.flush();
    }

    private static double computeShortestDistance(int slices, int rings, double radius, Point startCoordinate,
                                                  Point endCoordinate) {
        double segmentLineSectionSize = radius / rings;
        double anglePerSegment = 180.0 / slices;

        int minY = Math.min(startCoordinate.y, endCoordinate.y);
        double radiusPerRing = radius / rings;
        double radiusConsidered = radiusPerRing * minY;
        double arcLength = arcLength(anglePerSegment, radiusConsidered);

        double xDistance = arcLength * Math.abs(endCoordinate.x - startCoordinate.x);
        double yDistance = segmentLineSectionSize * Math.abs(endCoordinate.y - startCoordinate.y);
        double totalDistance1 = xDistance + yDistance;

        double totalDistance2 = segmentLineSectionSize * (startCoordinate.y + endCoordinate.y);
        return Math.min(totalDistance1, totalDistance2);
    }

    private static double arcLength(double angle, double radius) {
        return 2 * Math.PI * radius * angle / 360.0;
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