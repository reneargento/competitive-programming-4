package chapter7.section2.c.circles.only;

import java.io.*;
import java.util.StringTokenizer;

/**
 * Created by Rene Argento on 07/12/2026.
 */
public class PackingPolygons {

    private static class Point {
        double x;
        double y;

        public Point(double x, double y) {
            this.x = x;
            this.y = y;
        }
    }

    private static final double EPSILON = .0000000001;

    public static void main(String[] args) throws IOException {
        FastReader.init();
        OutputWriter outputWriter = new OutputWriter(System.out);
        int verticesNumber = FastReader.nextInt();

        while (verticesNumber != 0) {
            Point[] vertices = new Point[verticesNumber];
            for (int i = 0; i < vertices.length; i++) {
                vertices[i] = new Point(FastReader.nextInt(), FastReader.nextInt());
            }
            double radius = FastReader.nextDouble();

            String result = canPack(vertices, radius);
            outputWriter.printLine(result);
            verticesNumber = FastReader.nextInt();
        }
        outputWriter.flush();
    }

    private static String canPack(Point[] vertices, double radius) {
        for (int i = 0; i < vertices.length; i++) {
            for (int j = i + 1; j < vertices.length; j++) {
                Point[] center = circleCenterFrom2PointsAndRadius(vertices[i], vertices[j], radius);
                if (center == null) {
                    continue;
                }
                boolean distanceCheck1 = isAcceptedDistance(center[0], vertices, radius);
                boolean distanceCheck2 = isAcceptedDistance(center[1], vertices, radius);
                if (distanceCheck1 || distanceCheck2) {
                    return "The polygon can be packed in the circle.";
                }
            }
        }
        return "There is no way of packing that polygon.";
    }

    private static boolean isAcceptedDistance(Point center, Point[] vertices, double radius) {
        for (Point point : vertices) {
            double distanceToCenter = distanceBetweenPoints(point, center);
            if (distanceToCenter >= radius + EPSILON) {
                return false;
            }
        }
        return true;
    }
    private static double distanceBetweenPoints(Point point1, Point point2) {
        return Math.sqrt(Math.pow(point1.x - point2.x, 2) + Math.pow(point1.y - point2.y, 2));
    }

    private static Point[] circleCenterFrom2PointsAndRadius(Point point1, Point point2, double radius) {
        double distanceBetweenPoints = Math.sqrt(Math.pow(point1.x - point2.x, 2) + Math.pow(point1.y - point2.y, 2));

        if (distanceBetweenPoints == 0 || distanceBetweenPoints > 2 * radius) {
            return null;
        }
        // Point halfway between the two points
        double point3X = (point1.x + point2.x) / 2;
        double point3Y = (point1.y + point2.y) / 2;

        double baseX = Math.sqrt(Math.pow(radius, 2) - Math.pow(distanceBetweenPoints / 2, 2))
                * (point1.y - point2.y) / distanceBetweenPoints;
        double baseY = Math.sqrt(Math.pow(radius, 2) - Math.pow(distanceBetweenPoints / 2, 2))
                * (point2.x - point1.x) / distanceBetweenPoints;

        double center1X = point3X + baseX;
        double center1Y = point3Y + baseY;
        Point center1 = new Point(center1X, center1Y);

        double center2X = point3X - baseX;
        double center2Y = point3Y - baseY;
        Point center2 = new Point(center2X, center2Y);
        return new Point[]{ center1, center2 };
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