package chapter7.section2.b.lines;

import java.io.*;
import java.util.Arrays;
import java.util.StringTokenizer;

/**
 * Created by Rene Argento on 30/11/2026.
 */
public class WaterFalls {

    private static class Point {
        public double x;
        public double y;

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

    private static class LineSegment implements Comparable<LineSegment> {
        Point point1;
        Point point2;

        public LineSegment(Point point1, Point point2) {
            this.point1 = point1;
            this.point2 = point2;
        }

        private Point getFallingPoint() {
            if (point1.y < point2.y) {
                return point1;
            } else {
                return point2;
            }
        }

        @Override
        public int compareTo(LineSegment other) {
            double maxY = Math.max(point1.y, point2.y);
            double otherMaxY = Math.max(other.point1.y, other.point2.y);
            return Double.compare(otherMaxY, maxY);
        }
    }

    public static void main(String[] args) throws IOException {
        FastReader.init();
        OutputWriter outputWriter = new OutputWriter(System.out);
        int tests = FastReader.nextInt();

        for (int t = 0; t < tests; t++) {
            if (t > 0) {
                outputWriter.printLine();
            }

            LineSegment[] lineSegments = new LineSegment[FastReader.nextInt()];
            for (int i = 0; i < lineSegments.length; i++) {
                lineSegments[i] = new LineSegment(new Point(FastReader.nextInt(), FastReader.nextInt()),
                        new Point(FastReader.nextInt(), FastReader.nextInt()));
            }
            Arrays.sort(lineSegments);

            int sourcePoints = FastReader.nextInt();
            for (int s = 0; s < sourcePoints; s++) {
                Point sourcePoint = new Point(FastReader.nextInt(), FastReader.nextInt());
                int fallingPointX = computeFallingPointX(lineSegments, sourcePoint);
                outputWriter.printLine(fallingPointX);
            }
        }
        outputWriter.flush();
    }

    private static int computeFallingPointX(LineSegment[] lineSegments, Point sourcePoint) {
        int indexOfNearestSegment = getIndexOfNearestSegment(lineSegments, sourcePoint, 0);
        if (indexOfNearestSegment == -1) {
            return (int) Math.round(sourcePoint.x);
        }
        int fallingPointX = -1;

        while (indexOfNearestSegment != -1) {
            sourcePoint = lineSegments[indexOfNearestSegment].getFallingPoint();
            fallingPointX = (int) Math.round(sourcePoint.x);

            indexOfNearestSegment = getIndexOfNearestSegment(lineSegments, sourcePoint, indexOfNearestSegment);
        }
        return fallingPointX;
    }

    private static int getIndexOfNearestSegment(LineSegment[] lineSegments, Point sourcePoint, int startIndex) {
        double shortestDistance = Double.POSITIVE_INFINITY;
        int indexOfNearestSegment = -1;

        for (int i = startIndex; i < lineSegments.length; i++) {
            if (lineSegments[i].point1.y < sourcePoint.y
                    || lineSegments[i].point2.y < sourcePoint.y) {
                double distance = distanceFromPointToLineSegment(sourcePoint, lineSegments[i].point1, lineSegments[i].point2);
                if (distance < shortestDistance) {
                    shortestDistance = distance;
                    indexOfNearestSegment = i;
                }
            }
        }
        return indexOfNearestSegment;
    }

    private static double distanceFromPointToLineSegment(Point point, Point lineSegmentPoint1, Point lineSegmentPoint2) {
        Vector point1ToPointVector = new Vector(lineSegmentPoint1, point);
        Vector point1ToPoint2Vector = new Vector(lineSegmentPoint1, lineSegmentPoint2);

        double valueToScale = dotProduct(point1ToPointVector, point1ToPoint2Vector)
                / normalizedSquare(point1ToPoint2Vector);

        if (valueToScale < 0 || valueToScale > 1) {
            return Double.POSITIVE_INFINITY;
        }
        return distanceFromPointToLine(point, lineSegmentPoint1, lineSegmentPoint2);
    }

    private static double distanceFromPointToLine(Point point, Point linePoint1, Point linePoint2) {
        // Formula: c = a + u * ab
        Vector point1ToPointVector = new Vector(linePoint1, point);
        Vector point1ToPoint2Vector = new Vector(linePoint1, linePoint2);

        double valueToScale = dotProduct(point1ToPointVector, point1ToPoint2Vector)
                / normalizedSquare(point1ToPoint2Vector);
        Vector scaledVector = scale(point1ToPoint2Vector, valueToScale);

        Point closestPointInLine = translatePoint(linePoint1, scaledVector);
        return distanceBetweenPoints(point, closestPointInLine);
    }

    private static double dotProduct(Vector vector1, Vector vector2) {
        return vector1.x * vector2.x + vector1.y * vector2.y;
    }

    private static double normalizedSquare(Vector vector) {
        return vector.x * vector.x + vector.y * vector.y;
    }

    private static Vector scale(Vector vector, double size) {
        return new Vector(vector.x * size, vector.y * size);
    }

    static Point translatePoint(Point point, Vector vector) {
        return new Point(point.x + vector.x, point.y + vector.y);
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