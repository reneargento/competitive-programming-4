package chapter7.section2.b.lines;

import java.io.*;
import java.util.StringTokenizer;

/**
 * Created by Rene Argento on 04/12/2026.
 */
public class WhiteWaterRafting {

    private static class Point {
        double x;
        double y;

        public Point(double x, double y) {
            this.x = x;
            this.y = y;
        }
    }

    private static class Vector {
        double x;
        double y;

        public Vector(Point point1, Point point2) {
            x = point2.x - point1.x;
            y = point2.y - point1.y;
        }
    }

    public static void main(String[] args) throws IOException {
        FastReader.init();
        OutputWriter outputWriter = new OutputWriter(System.out);
        int tests = FastReader.nextInt();

        for (int t = 0; t < tests; t++) {
            Point[] innerPolygon = readPolygon();
            Point[] outerPolygon = readPolygon();

            double maxRaftRadius = computeMaxRaftRadius(innerPolygon, outerPolygon);
            outputWriter.printLine(maxRaftRadius);
        }
        outputWriter.flush();
    }

    private static double computeMaxRaftRadius(Point[] innerPolygon, Point[] outerPolygon) {
        double distance1 = computeMinimumPointSegmentDistance(innerPolygon, outerPolygon);
        double distance2 = computeMinimumPointSegmentDistance(outerPolygon, innerPolygon);
        return Math.min(distance1, distance2);
    }

    private static double computeMinimumPointSegmentDistance(Point[] points, Point[] lineSegments) {
        double minDistance = Double.POSITIVE_INFINITY;

        for (int i = 0; i < lineSegments.length - 1; i++) {
            for (Point point : points) {
                double distance = distanceFromPointToLineSegment(point, lineSegments[i], lineSegments[i + 1]);
                minDistance = Math.min(minDistance, distance);
            }
        }
        return minDistance / 2;
    }

    private static Point[] readPolygon() throws IOException {
        Point[] polygon = new Point[FastReader.nextInt() + 1];
        for (int i = 0; i < polygon.length - 1; i++) {
            polygon[i] = new Point(FastReader.nextInt(), FastReader.nextInt());
        }
        polygon[polygon.length - 1] = polygon[0];
        return polygon;
    }

    private static double distanceFromPointToLineSegment(Point point, Point lineSegmentPoint1, Point lineSegmentPoint2) {
        Vector point1ToPointVector = new Vector(lineSegmentPoint1, point);
        Vector point1ToPoint2Vector = new Vector(lineSegmentPoint1, lineSegmentPoint2);

        double valueToScale = dotProduct(point1ToPointVector, point1ToPoint2Vector)
                / normalizedSquare(point1ToPoint2Vector);

        if (valueToScale < 0) {
            // Closer to lineSegmentPoint1
            return distanceBetweenPoints(point, lineSegmentPoint1);
        }
        if (valueToScale > 1) {
            // Closer to lineSegmentPoint2
            return distanceBetweenPoints(point, lineSegmentPoint2);
        }
        return distanceFromPointToLine(point, lineSegmentPoint1, lineSegmentPoint2);
    }

    private static double distanceFromPointToLine(Point point, Point linePoint1, Point linePoint2) {
        double numerator = Math.abs((linePoint2.y - linePoint1.y) * point.x
                - (linePoint2.x - linePoint1.x) * point.y
                + linePoint2.x * linePoint1.y
                - linePoint2.y * linePoint1.x);
        double denominator = Math.sqrt(Math.pow(linePoint2.y - linePoint1.y, 2) + Math.pow(linePoint2.x - linePoint1.x, 2));
        return numerator / denominator;
    }

    private static double dotProduct(Vector vector1, Vector vector2) {
        return vector1.x * vector2.x + vector1.y * vector2.y;
    }

    private static double normalizedSquare(Vector vector) {
        return vector.x * vector.x + vector.y * vector.y;
    }

    private static double distanceBetweenPoints(Point point1, Point point2) {
        return Math.sqrt(Math.pow(point1.x - point2.x, 2) + Math.pow(point1.y - point2.y, 2));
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