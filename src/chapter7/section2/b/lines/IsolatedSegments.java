package chapter7.section2.b.lines;

import java.io.*;
import java.util.StringTokenizer;

/**
 * Created by Rene Argento on 03/12/2026.
 */
public class IsolatedSegments {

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
            LineSegment[] lineSegments = new LineSegment[FastReader.nextInt()];
            for (int i = 0; i < lineSegments.length; i++) {
                lineSegments[i] = new LineSegment(
                        new Point(FastReader.nextInt(), FastReader.nextInt()),
                        new Point(FastReader.nextInt(), FastReader.nextInt())
                );
            }
            int isolatedSegments = countIsolatedSegments(lineSegments);
            outputWriter.printLine(isolatedSegments);
        }
        outputWriter.flush();
    }

    private static int countIsolatedSegments(LineSegment[] lineSegments) {
        int isolatedSegments = 0;
        for (int i = 0; i < lineSegments.length; i++) {
            boolean isIsolated = true;

            for (int j = 0; j < lineSegments.length; j++) {
                if (i == j) {
                    continue;
                }
                if (intersection(lineSegments[i], lineSegments[j]) != null) {
                    isIsolated = false;
                    break;
                }
            }

            if (isIsolated) {
                isolatedSegments++;
            }
        }
        return isolatedSegments;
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