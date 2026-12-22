package chapter7.section2.c.circles.only;

import java.io.*;
import java.util.StringTokenizer;

/**
 * Created by Rene Argento on 18/12/2026.
 */
public class Watchdog {

    private static class Point {
        int x;
        int y;

        public Point(int x, int y) {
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
            int squareLength = FastReader.nextInt();
            Point[] latches = new Point[FastReader.nextInt()];
            for (int i = 0; i < latches.length; i++) {
                latches[i] = new Point(FastReader.nextInt(), FastReader.nextInt());
            }

            Point leashLocation = computeLeashLocation(squareLength, latches);
            if (leashLocation == null) {
                outputWriter.printLine("poodle");
            } else {
                outputWriter.printLine(leashLocation.x + " " + leashLocation.y);
            }
        }
        outputWriter.flush();
    }

    private static Point computeLeashLocation(int squareLength, Point[] latches) {
        Point leashLocation = null;
        Point[] corners = new Point[] {
                new Point(0, 0),
                new Point(0, squareLength),
                new Point(squareLength, 0),
                new Point(squareLength, squareLength)
        };

        for (int x = 0; x <= squareLength; x++) {
            for (int y = 0; y <= squareLength; y++) {
                boolean valid = true;
                double longestDistanceToLatch = 0;
                Point point = new Point(x, y);

                for (Point latch : latches) {
                    if (point.x == latch.x && point.y == latch.y) {
                        valid = false;
                        break;
                    }
                    double distanceToLatch = distanceBetweenPoints(point, latch);
                    longestDistanceToLatch = Math.max(longestDistanceToLatch, distanceToLatch);
                }

                double shortestDistanceToEdge = computeShortestDistanceToEdge(point, corners);
                if (valid && shortestDistanceToEdge >= longestDistanceToLatch) {
                    if (leashLocation == null
                            || (point.x < leashLocation.x)
                            || (point.x == leashLocation.x && point.y < leashLocation.y) ) {
                        leashLocation = point;
                    }
                }
            }
        }
        return leashLocation;
    }

    private static double computeShortestDistanceToEdge(Point point, Point[] corners) {
        double distance1 = distanceFromPointToLineSegment(point, corners[0], corners[1]);
        double distance2 = distanceFromPointToLineSegment(point, corners[0], corners[2]);
        double distance3 = distanceFromPointToLineSegment(point, corners[1], corners[3]);
        double distance4 = distanceFromPointToLineSegment(point, corners[2], corners[3]);
        return Math.min(Math.min(Math.min(distance1, distance2), distance3), distance4);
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
        return numerator / distanceBetweenPoints(linePoint1, linePoint2);
    }

    private static double distanceBetweenPoints(Point point1, Point point2) {
        return Math.sqrt(Math.pow(point1.x - point2.x, 2) + Math.pow(point1.y - point2.y, 2));
    }

    private static double dotProduct(Vector vector1, Vector vector2) {
        return vector1.x * vector2.x + vector1.y * vector2.y;
    }

    private static double normalizedSquare(Vector vector) {
        return vector.x * vector.x + vector.y * vector.y;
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