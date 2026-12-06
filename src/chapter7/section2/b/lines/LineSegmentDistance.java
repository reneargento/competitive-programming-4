package chapter7.section2.b.lines;

import java.io.*;
import java.util.Objects;
import java.util.StringTokenizer;

/**
 * Created by Rene Argento on 04/12/2026.
 */
public class LineSegmentDistance {

    private static class Point {
        double x;
        double y;

        public Point(double x, double y) {
            this.x = x;
            this.y = y;
        }

        @Override
        public boolean equals(Object o) {
            if (o == null || getClass() != o.getClass()) return false;
            Point point = (Point) o;
            return Double.compare(x, point.x) == 0 && Double.compare(y, point.y) == 0;
        }

        @Override
        public int hashCode() {
            return Objects.hash(x, y);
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

    private static class LineSegment {
        public Point start, end;
        public double slope, yIntercept;

        public LineSegment(Point start, Point end) {
            this.start = start;
            this.end = end;

            if (start.x == end.x) { // Vertical line
                slope = Double.POSITIVE_INFINITY;
                yIntercept = Double.POSITIVE_INFINITY;
            } else {
                slope = (end.y - start.y) / (end.x - start.x);
                yIntercept = end.y - slope * end.x;
            }
        }

        public boolean isVertical() {
            return slope == Double.POSITIVE_INFINITY;
        }

        public double getYIntersectionFromXIntersection(double x) {
            if (isVertical()) {
                return Double.POSITIVE_INFINITY;
            }
            return slope * x + yIntercept;
        }
    }

    private static final double EPSILON = 1E-9;

    public static void main(String[] args) throws IOException {
        FastReader.init();
        OutputWriter outputWriter = new OutputWriter(System.out);
        int tests = FastReader.nextInt();

        for (int t = 0; t < tests; t++) {
            Point lineSegment1Start = new Point(FastReader.nextInt(), FastReader.nextInt());
            Point lineSegment1End = new Point(FastReader.nextInt(), FastReader.nextInt());
            Point lineSegment2Start = new Point(FastReader.nextInt(), FastReader.nextInt());
            Point lineSegment2End = new Point(FastReader.nextInt(), FastReader.nextInt());
            double lineSegmentDistance = computeLineSegmentDistance(lineSegment1Start, lineSegment1End,
                    lineSegment2Start, lineSegment2End);
            outputWriter.printLine(String.format("%.2f", lineSegmentDistance));
        }
        outputWriter.flush();
    }

    private static double computeLineSegmentDistance(Point lineSegment1Start, Point lineSegment1End,
                                                     Point lineSegment2Start, Point lineSegment2End) {
        LineSegment lineSegment1 = new LineSegment(lineSegment1Start, lineSegment1End);
        LineSegment lineSegment2 = new LineSegment(lineSegment2Start, lineSegment2End);
        if (intersection(lineSegment1, lineSegment2) != null) {
            return 0;
        }

        if (lineSegment1Start.equals(lineSegment1End) && lineSegment2Start.equals(lineSegment2End)) {
            return distanceBetweenPoints(lineSegment1Start, lineSegment2Start);
        }

        double distance1 = distanceFromPointToLineSegment(lineSegment1Start, lineSegment2Start, lineSegment2End);
        double distance2 = distanceFromPointToLineSegment(lineSegment1End, lineSegment2Start, lineSegment2End);
        double distance3 = distanceFromPointToLineSegment(lineSegment2Start, lineSegment1Start, lineSegment1End);
        double distance4 = distanceFromPointToLineSegment(lineSegment2End, lineSegment1Start, lineSegment1End);
        return Math.min(Math.min(Math.min(distance1, distance2), distance3), distance4);
    }

    private static double distanceFromPointToLineSegment(Point point, Point lineSegmentPoint1, Point lineSegmentPoint2) {
        if (lineSegmentPoint1.equals(lineSegmentPoint2)) {
            return distanceBetweenPoints(point, lineSegmentPoint1);
        }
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

    private static Point intersection(LineSegment line1, LineSegment line2) {
        if (line1.slope == line2.slope) { // Parallel lines
            if (line1.yIntercept != line2.yIntercept) return null;

            if (isBetween(line1.start, line2.start, line1.end)) return line2.start;
            if (isBetween(line1.start, line2.end, line1.end)) return line2.end;
            if (isBetween(line2.start, line1.start, line2.end)) return line1.start;
            if (isBetween(line2.start, line1.end, line2.end)) return line1.end;
            return null;
        }

        // Compute intersection point for infinite lines
        double xIntersection;
        if (line1.isVertical() || line2.isVertical()) {
            // A vertical line is not described by the y = m * x + b equation, it is described by the x = x1 equation
            xIntersection = line1.isVertical() ? line1.start.x : line2.start.x;
        } else { // Set y = m * x + b equations equal and solve for x (where m is the slope and b is the y-intercept)
            xIntersection = (line2.yIntercept - line1.yIntercept) / (line1.slope - line2.slope);
        }
        // Compute y intersection point using a non-vertical line
        double yIntersection = line1.isVertical() ? line2.getYIntersectionFromXIntersection(xIntersection) :
                line1.getYIntersectionFromXIntersection(xIntersection);
        Point intersection = new Point(xIntersection, yIntersection);

        // Check if intersection point is within both line segments
        if (isBetween(line1.start, intersection, line1.end) && isBetween(line2.start, intersection, line2.end)) {
            return intersection;
        }
        return null;
    }

    private static boolean isBetween(Point start, Point middle, Point end) {
        return isBetween(start.x, middle.x, end.x) && isBetween(start.y, middle.y, end.y);
    }

    // Checks if middle is between start and end
    private static boolean isBetween(double start, double middle, double end) {
        return middle >= Math.min(start, end) - EPSILON &&
                middle <= Math.max(start, end) + EPSILON;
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