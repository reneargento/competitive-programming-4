package chapter7.section2.e.triangles.plus.circles;

import java.io.*;
import java.util.StringTokenizer;

/**
 * Created by Rene Argento on 29/12/2026.
 */
public class BoundingBox {

    private static class Point {
        double x;
        double y;

        public Point(double x, double y) {
            this.x = x;
            this.y = y;
        }
    }

    private static final double EPSILON = 1E-9;

    public static void main(String[] args) throws IOException {
        FastReader.init();
        OutputWriter outputWriter = new OutputWriter(System.out);
        int vertices = FastReader.nextInt();

        int polygonId = 1;
        while (vertices != 0) {
            Point point1 = new Point(FastReader.nextDouble(), FastReader.nextDouble());
            Point point2 = new Point(FastReader.nextDouble(), FastReader.nextDouble());
            Point point3 = new Point(FastReader.nextDouble(), FastReader.nextDouble());

            double smallestRectangleArea = computeSmallestRectangleArea(vertices, point1, point2, point3);
            outputWriter.printLine(String.format("Polygon %d: %.3f", polygonId, smallestRectangleArea));
            polygonId++;
            vertices = FastReader.nextInt();
        }
        outputWriter.flush();
    }

    private static double computeSmallestRectangleArea(int vertices, Point point1, Point point2, Point point3) {
        Point center = center(point1, point2, point3);
        double angleInDegrees = 360.0 / vertices;

        double minX = Double.POSITIVE_INFINITY;
        double maxX = Double.NEGATIVE_INFINITY;
        double minY = Double.POSITIVE_INFINITY;
        double maxY = Double.NEGATIVE_INFINITY;

        Point currentPoint = point1;
        for (int i = 0; i < vertices; i++) {
            minX = Math.min(minX, currentPoint.x);
            maxX = Math.max(maxX, currentPoint.x);
            minY = Math.min(minY, currentPoint.y);
            maxY = Math.max(maxY, currentPoint.y);
            currentPoint = rotatePoint(currentPoint, angleInDegrees, center);
        }

        double width = maxX - minX;
        double height = maxY - minY;
        return width * height;
    }

    private static Point rotatePoint(Point point, double degrees, Point center) {
        double radians = Math.toRadians(degrees);
        double deltaX = point.x - center.x;
        double deltaY = point.y - center.y;

        double rotatedX = deltaX * Math.cos(radians) - deltaY * Math.sin(radians);
        double rotatedY = deltaX * Math.sin(radians) + deltaY * Math.cos(radians);
        return new Point(rotatedX + center.x, rotatedY + center.y);
    }

    private static Point center(Point point1, Point point2, Point point3) {
        double determinant = 2 * (point1.x * (point2.y - point3.y)
                + point2.x * (point3.y - point1.y)
                + point3.x * (point1.y - point2.y));

        if (Math.abs(determinant) < EPSILON) {
            // Points are collinear (or numerically almost collinear)
            return null;
        }

        double point1Squared = point1.x * point1.x + point1.y * point1.y;
        double point2Squared = point2.x * point2.x + point2.y * point2.y;
        double point3Squared = point3.x * point3.x + point3.y * point3.y;

        double centerX = (point1Squared * (point2.y - point3.y)
                + point2Squared * (point3.y - point1.y)
                + point3Squared * (point1.y - point2.y)) / determinant;
        double centerY = (point1Squared * (point3.x - point2.x)
                + point2Squared * (point1.x - point3.x)
                + point3Squared * (point2.x - point1.x)) / determinant;
        return new Point(centerX, centerY);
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