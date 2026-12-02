package chapter7.section2.b.lines;

import java.io.*;
import java.util.Objects;
import java.util.StringTokenizer;

/**
 * Created by Rene Argento on 30/11/2026.
 */
public class IntersectingLines {

    private static class Point {
        public double x;
        public double y;

        public Point(double x, double y) {
            this.x = x;
            this.y = y;
        }
    }

    private static class Line {
        public double a;
        public double b;
        public double c;

        public Line(double a, double b, double c) {
            this.a = a;
            this.b = b;
            this.c = c;
        }

        @Override
        public boolean equals(Object o) {
            if (o == null || getClass() != o.getClass()) return false;
            Line line = (Line) o;
            return Double.compare(a, line.a) == 0 && Double.compare(b, line.b) == 0 && Double.compare(c, line.c) == 0;
        }

        @Override
        public int hashCode() {
            return Objects.hash(a, b, c);
        }
    }

    private static class Result {
        String intersectionType;
        double intersectionX;
        double intersectionY;

        public Result(String intersectionType, double intersectionX, double intersectionY) {
            this.intersectionType = intersectionType;
            this.intersectionX = intersectionX;
            this.intersectionY = intersectionY;
        }
    }

    private static final double EPSILON = 1E-9;

    public static void main(String[] args) throws IOException {
        FastReader.init();
        OutputWriter outputWriter = new OutputWriter(System.out);
        int tests = FastReader.nextInt();

        outputWriter.printLine("INTERSECTING LINES OUTPUT");
        for (int t = 0; t < tests; t++) {
            Point[] points = new Point[4];
            for (int i = 0; i < points.length; i++) {
                points[i] = new Point(FastReader.nextInt(), FastReader.nextInt());
            }

            Result result = computeIntersection(points);
            outputWriter.print(result.intersectionType);
            if (result.intersectionType.equals("POINT")) {
                outputWriter.print(String.format(" %.2f %.2f", result.intersectionX, result.intersectionY));
            }
            outputWriter.printLine();
        }
        outputWriter.printLine("END OF OUTPUT");
        outputWriter.flush();
    }

    private static Result computeIntersection(Point[] points) {
        Line line1 = pointsToLine(points[0], points[1]);
        Line line2 = pointsToLine(points[2], points[3]);

        if (line1.equals(line2)) {
            return new Result("LINE", 0, 0);
        }
        if (areLinesParallel(line1, line2)) {
            return new Result("NONE", 0, 0);
        }
        Point intersectionPoint = intersection(line1, line2);
        return new Result("POINT", intersectionPoint.x, intersectionPoint.y);
    }

    private static Point intersection(Line line1, Line line2) {
        // Solve system of 2 linear algebraic equations with 2 unknowns
        double pointX = (line2.b * line1.c - line1.b * line2.c) / (line2.a * line1.b - line1.a * line2.b);
        double pointY;

        // Special case: test for vertical line to avoid division by zero
        if (Math.abs(line1.b) > EPSILON) {
            pointY = -(line1.a * pointX + line1.c);
        } else {
            pointY = -(line2.a * pointX + line2.c);
        }
        return new Point(pointX, pointY);
    }

    private static boolean areLinesParallel(Line line1, Line line2) {
        return Math.abs(line1.a * line2.b
                - line2.a * line1.b) < EPSILON;
    }

    private static Line pointsToLine(Point point1, Point point2) {
        double a;
        double b;
        double c;

        if (Math.abs(point1.x - point2.x) < EPSILON) {
            // Vertical line
            a = 1;
            b = 0;
            c = -point1.x;
        } else {
            a = -(point1.y - point2.y) / (point1.x - point2.x);
            b = 1;
            c = -(a * point1.x) - point1.y;
        }
        return new Line(a, b, c);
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