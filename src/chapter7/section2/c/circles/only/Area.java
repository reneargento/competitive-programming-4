package chapter7.section2.c.circles.only;

import java.io.*;
import java.util.StringTokenizer;

/**
 * Created by Rene Argento on 14/12/2026.
 */
public class Area {

    private static class Point {
        double x;
        double y;

        public Point(double x, double y) {
            this.x = x;
            this.y = y;
        }
    }

    public static void main(String[] args) throws IOException {
        FastReader.init();
        OutputWriter outputWriter = new OutputWriter(System.out);

        int pointsNumber = FastReader.nextInt();
        while (pointsNumber != 0) {
            double radius = FastReader.nextDouble();
            Point[] points = new Point[pointsNumber];
            for (int i = 0; i < points.length; i++) {
                points[i] = new Point(FastReader.nextDouble(), FastReader.nextDouble());
            }

            double area = computeArea(points, radius);
            outputWriter.printLine(String.format("%.5f", area));
            pointsNumber = FastReader.nextInt();
        }
        outputWriter.flush();
    }

    private static double computeArea(Point[] points, double radius) {
        long pointsInsideShape = 0;
        Point[] centers = new Point[] {
                new Point(0, 0),
                new Point(radius, 0),
                new Point(radius, radius),
                new Point(0, radius)
        };

        for (Point point : points) {
            if (isInsideAllCircles(point, centers, radius)) {
                pointsInsideShape++;
            }
        }
        return pointsInsideShape * radius * radius / points.length;
    }

    private static boolean isInsideAllCircles(Point point, Point[] centers, double radius) {
        for (Point center : centers) {
            if (isPointInsideCircle(point, center, radius) == 2) {
                return false;
            }
        }
        return true;
    }

    private static int isPointInsideCircle(Point point, Point center, double radius) {
        double xDistance = point.x - center.x;
        double yDistance = point.y - center.y;
        double distanceSquared = xDistance * xDistance + yDistance * yDistance;
        double radiusSquared = radius * radius;

        if (distanceSquared < radiusSquared) {
            return 0; // Inside
        }
        if (distanceSquared == radiusSquared) {
            return 1; // On the border / circumference
        }
        return 2; // Outside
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