package chapter7.section2.b.lines;

import java.io.*;
import java.util.StringTokenizer;

/**
 * Created by Rene Argento on 29/11/2026.
 */
public class Railway {

    private static class Point {
        double x;
        double y;

        public Point(double x, double y) {
            this.x = x;
            this.y = y;
        }
    }

    private static class Vector {
        public double x;
        public double y;

        public Vector(double x, double y) {
            this.x = x;
            this.y = y;
        }

        public Vector(Point point1, Point point2) {
            x = point2.x - point1.x;
            y = point2.y - point1.y;
        }
    }

    private static class ClosestPoint {
        double distance;
        Point closestPoint;

        public ClosestPoint(double distance, Point closestPoint) {
            this.distance = distance;
            this.closestPoint = closestPoint;
        }
    }

    public static void main(String[] args) throws IOException {
        FastReader.init();
        OutputWriter outputWriter = new OutputWriter(System.out);

        String line = FastReader.getLine();
        while (line != null) {
            Point mPoint = new Point(Double.parseDouble(line), FastReader.nextDouble());
            Point[] segments = new Point[FastReader.nextInt() + 1];
            for (int i = 0; i < segments.length; i++) {
                segments[i] = new Point(FastReader.nextDouble(), FastReader.nextDouble());
            }

            Point stationLocation = computeStationLocation(mPoint, segments);
            outputWriter.printLine(String.format("%.4f", stationLocation.x));
            outputWriter.printLine(String.format("%.4f", stationLocation.y));
            line = FastReader.getLine();
        }
        outputWriter.flush();
    }

    private static Point computeStationLocation(Point mPoint, Point[] segments) {
        ClosestPoint closestPoint = null;
        for (int i = 0; i < segments.length - 1; i++) {
            ClosestPoint pointCandidate = distanceFromPointToLineSegment(mPoint, segments[i], segments[i + 1]);
            if (closestPoint == null
                    || pointCandidate.distance < closestPoint.distance) {
                closestPoint = pointCandidate;
            }
        }
        return closestPoint.closestPoint;
    }

    private static ClosestPoint distanceFromPointToLineSegment(Point point, Point lineSegmentPoint1, Point lineSegmentPoint2) {
        Vector point1ToPointVector = new Vector(lineSegmentPoint1, point);
        Vector point1ToPoint2Vector = new Vector(lineSegmentPoint1, lineSegmentPoint2);

        double valueToScale = dotProduct(point1ToPointVector, point1ToPoint2Vector)
                / normalizedSquare(point1ToPoint2Vector);

        if (valueToScale < 0) {
            // Closer to lineSegmentPoint1
            double distance = distanceBetweenPoints(point, lineSegmentPoint1);
            return new ClosestPoint(distance, lineSegmentPoint1);
        }
        if (valueToScale > 1) {
            // Closer to lineSegmentPoint2
            double distance = distanceBetweenPoints(point, lineSegmentPoint2);
            return new ClosestPoint(distance, lineSegmentPoint2);
        }
        return distanceFromPointToLine(point, lineSegmentPoint1, lineSegmentPoint2);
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

    private static ClosestPoint distanceFromPointToLine(Point point, Point linePoint1, Point linePoint2) {
        // Formula: c = a + u * ab
        Vector point1ToPointVector = new Vector(linePoint1, point);
        Vector point1ToPoint2Vector = new Vector(linePoint1, linePoint2);

        double valueToScale = dotProduct(point1ToPointVector, point1ToPoint2Vector)
                / normalizedSquare(point1ToPoint2Vector);
        Vector scaledVector = scale(point1ToPoint2Vector, valueToScale);

        Point closestPointInLine = translatePoint(linePoint1, scaledVector);
        double distance = distanceBetweenPoints(point, closestPointInLine);
        return new ClosestPoint(distance, closestPointInLine);
    }

    private static Vector scale(Vector vector, double size) {
        return new Vector(vector.x * size, vector.y * size);
    }

    private static Point translatePoint(Point point, Vector vector) {
        return new Point(point.x + vector.x, point.y + vector.y);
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

        private static String getLine() throws IOException {
            return reader.readLine();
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