package chapter7.section2.c.circles.only;

import java.io.*;
import java.util.StringTokenizer;

/**
 * Created by Rene Argento on 09/12/2026.
 */
public class RopeCrisisInRopeland {

    private static class Point {
        double x;
        double y;

        public Point(double x, double y) {
            this.x = x;
            this.y = y;
        }
    }

    private static final double EPSILON = 1E-8;

    public static void main(String[] args) throws IOException {
        FastReader.init();
        OutputWriter outputWriter = new OutputWriter(System.out);
        int tests = FastReader.nextInt();

        for (int t = 0; t < tests; t++) {
            Point point1 = new Point(FastReader.nextDouble(), FastReader.nextDouble());
            Point point2 = new Point(FastReader.nextDouble(), FastReader.nextDouble());
            double radius = FastReader.nextDouble();

            double minimumRopeLength = computeMinimumRopeLength(point1, point2, radius);
            outputWriter.printLine(String.format("%.3f", minimumRopeLength));
        }
        outputWriter.flush();
    }

    private static double computeMinimumRopeLength(Point point1, Point point2, double radius) {
        Point center = new Point(0, 0);
        double distanceCenterPoint1 = distanceBetweenPoints(center, point1);
        double distanceCenterPoint2 = distanceBetweenPoints(center, point2);
        double distancePoint1Point2 = distanceBetweenPoints(point1, point2);

        if (!intersectsCircle(distanceCenterPoint1, distanceCenterPoint2, distancePoint1Point2, radius)) {
            return distancePoint1Point2;
        }
        double tangentLength1 = Math.sqrt(distanceCenterPoint1 * distanceCenterPoint1 - radius * radius);
        double tangentLength2 = Math.sqrt(distanceCenterPoint2 * distanceCenterPoint2 - radius * radius);

        double cosine = (distanceCenterPoint1 * distanceCenterPoint1
                + distanceCenterPoint2 * distanceCenterPoint2
                - distancePoint1Point2 * distancePoint1Point2) / (2 * distanceCenterPoint1 * distanceCenterPoint2);

        double centralAngle = Math.acos(cosine);
        double tangentAngle1 = Math.acos(radius / distanceCenterPoint1);
        double tangentAngle2 = Math.acos(radius / distanceCenterPoint2);
        double arcAngle = centralAngle - tangentAngle1 - tangentAngle2;
        return tangentLength1 + tangentLength2 + arcAngle * radius;
    }

    private static double distanceBetweenPoints(Point point1, Point point2) {
        return Math.sqrt(Math.pow(point1.x - point2.x, 2) + Math.pow(point1.y - point2.y, 2));
    }

    private static boolean intersectsCircle(double sideLength1, double sideLength2, double sideLength3, double radius) {
        if (compare(sideLength1) <= 0 || compare(sideLength2) <= 0 || compare(sideLength3) <= 0) {
            return false;
        }
        if (sideLength1 * sideLength1 >= sideLength2 * sideLength2 + sideLength3 * sideLength3) {
            return compare(sideLength2 - radius) < 0;
        }
        if (sideLength2 * sideLength2 >= sideLength1 * sideLength1 + sideLength3 * sideLength3) {
            return compare(sideLength1 - radius) < 0;
        }
        double semiPerimeter = (sideLength1 + sideLength2 + sideLength3) / 2;
        double area = Math.sqrt(semiPerimeter * (semiPerimeter - sideLength1)
                * (semiPerimeter - sideLength2) * (semiPerimeter - sideLength3));
        double altitude = 2 * area / sideLength3;
        return compare(altitude - radius) < 0;
    }

    private static int compare(double value) {
        if (Math.abs(value) < EPSILON) {
            return 0;
        }
        return value > 0 ? 1 : -1;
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