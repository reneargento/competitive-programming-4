package chapter7.section2.b.lines;

import java.io.*;
import java.util.StringTokenizer;

/**
 * Created by Rene Argento on 30/11/2026.
 */
public class Intersection {

    private static class Point {
        public double x, y;

        public Point(double x, double y) {
            this.x = x;
            this.y = y;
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
            Point lineSegmentStart = new Point(FastReader.nextInt(), FastReader.nextInt());
            Point lineSegmentEnd = new Point(FastReader.nextInt(), FastReader.nextInt());
            LineSegment lineSegment = new LineSegment(lineSegmentStart, lineSegmentEnd);
            Point topLeftRectangle = new Point(FastReader.nextInt(), FastReader.nextInt());
            Point bottomRightRectangle = new Point(FastReader.nextInt(), FastReader.nextInt());

            String result = hasIntersection(lineSegment, topLeftRectangle, bottomRightRectangle);
            outputWriter.printLine(result);
        }
        outputWriter.flush();
    }

    private static String hasIntersection(LineSegment lineSegment, Point topLeftRectangle, Point bottomRightRectangle) {
        LineSegment[] lineSegments = buildRectangleSegments(topLeftRectangle, bottomRightRectangle);
        for (LineSegment rectangleSegment : lineSegments) {
            if (intersection(lineSegment, rectangleSegment) != null) {
                return "T";
            }
        }

        double minX = Math.min(topLeftRectangle.x, bottomRightRectangle.x);
        double maxX = Math.max(topLeftRectangle.x, bottomRightRectangle.x);
        double minY = Math.min(topLeftRectangle.y, bottomRightRectangle.y);
        double maxY = Math.max(topLeftRectangle.y, bottomRightRectangle.y);

        Point lineSegmentStart = lineSegment.start;
        if (minX < lineSegmentStart.x
                && lineSegmentStart.x < maxX
                && minY < lineSegmentStart.y
                && lineSegmentStart.y < maxY) {
            return "T";
        }
        return "F";
    }

    private static LineSegment[] buildRectangleSegments(Point topLeftRectangle, Point bottomRightRectangle) {
        LineSegment[] lineSegments = new LineSegment[4];
        lineSegments[0] = new LineSegment(
                new Point(topLeftRectangle.x, topLeftRectangle.y),
                new Point(bottomRightRectangle.x, topLeftRectangle.y)
        );
        lineSegments[1] = new LineSegment(
                new Point(topLeftRectangle.x, topLeftRectangle.y),
                new Point(topLeftRectangle.x, bottomRightRectangle.y)
        );
        lineSegments[2] = new LineSegment(
                new Point(bottomRightRectangle.x, topLeftRectangle.y),
                new Point(bottomRightRectangle.x, bottomRightRectangle.y)
        );
        lineSegments[3] = new LineSegment(
                new Point(topLeftRectangle.x, bottomRightRectangle.y),
                new Point(bottomRightRectangle.x, bottomRightRectangle.y)
        );
        return lineSegments;
    }

    private static Point intersection(LineSegment line1, LineSegment line2) {
        // Parallel lines only intercept if they have the same y-intercept (are the same line) and if the start or
        // the end of one line is within the other line.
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