package chapter7.section2.d.triangles.trigonometry;

import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

/**
 * Created by Rene Argento on 23/12/2026.
 */
public class Intervals {

    private static class Point {
        double x;
        double y;

        public Point(double x, double y) {
            this.x = x;
            this.y = y;
        }
    }

    private static class Vector {
        double x;
        double y;

        public Vector(double x, double y) {
            this.x = x;
            this.y = y;
        }
    }

    private static class Circle {
        Point center;
        double radius;

        public Circle(Point center, double radius) {
            this.center = center;
            this.radius = radius;
        }
    }

    private static class Interval implements Comparable<Interval> {
        double start;
        double end;

        public Interval(double start, double end) {
            this.start = start;
            this.end = end;
        }

        @Override
        public int compareTo(Interval other) {
            return Double.compare(start, other.start);
        }
    }

    private static final double EPSILON = 1E-9;

    public static void main(String[] args) throws IOException {
        FastReader.init();
        OutputWriter outputWriter = new OutputWriter(System.out);

        int pipesNumber = FastReader.nextInt();

        while (pipesNumber != 0) {
            Point lightSource = new Point(FastReader.nextInt(), FastReader.nextInt());
            Circle[] pipes = new Circle[pipesNumber];
            for (int i = 0; i < pipes.length; i++) {
                pipes[i] = new Circle(new Point(FastReader.nextInt(), FastReader.nextInt()), FastReader.nextInt());
            }

            List<Interval> intervals = computeIntervals(lightSource, pipes);
            for (Interval interval : intervals) {
                outputWriter.printLine(String.format("%.2f %.2f", interval.start, interval.end));
            }
            outputWriter.printLine();
            pipesNumber = FastReader.nextInt();
        }
        outputWriter.flush();
    }

    private static List<Interval> computeIntervals(Point lightSource, Circle[] pipes) {
        List<Interval> allIntervals = new ArrayList<>();
        for (Circle pipe : pipes) {
            double hypotenuse = distanceBetweenPoints(lightSource, pipe.center);
            double sourceTangentDistance = Math.sqrt(hypotenuse * hypotenuse - pipe.radius * pipe.radius);
            double angleInDegrees = computeAngleGivenOppositeHypotenuse(pipe.radius, hypotenuse);

            Vector sourceCenterVector = new Vector(pipe.center.x - lightSource.x, pipe.center.y - lightSource.y);
            Vector normalizedVector = scale(sourceCenterVector, 1 / hypotenuse);

            Vector rotatedVector1 = rotateVector(normalizedVector, -angleInDegrees);
            Vector scaledTangent1 = scale(rotatedVector1, sourceTangentDistance);
            Point tangentPoint1 = translatePoint(lightSource, scaledTangent1);

            Vector rotatedVector2 = rotateVector(normalizedVector, angleInDegrees);
            Vector scaledTangent2 = scale(rotatedVector2, sourceTangentDistance);
            Point tangentPoint2 = translatePoint(lightSource, scaledTangent2);

            double tangent1Slope = computeLineSlope(lightSource, tangentPoint1);
            double tangent2Slope = computeLineSlope(lightSource, tangentPoint2);
            double xCoordinate1 = getXCoordinate(tangentPoint1, tangent1Slope);
            double xCoordinate2 = getXCoordinate(tangentPoint2, tangent2Slope);
            allIntervals.add(new Interval(xCoordinate1, xCoordinate2));
        }
        return mergeIntervals(allIntervals);
    }

    private static List<Interval> mergeIntervals(List<Interval> allIntervals) {
        if (allIntervals.isEmpty()) {
            return allIntervals;
        }
        List<Interval> mergedIntervals = new ArrayList<>();
        Collections.sort(allIntervals);

        double start = allIntervals.get(0).start;
        double end = allIntervals.get(0).end;
        for (int i = 1; i < allIntervals.size(); i++) {
            Interval currentInterval = allIntervals.get(i);

            if (currentInterval.start > end) {
                mergedIntervals.add(new Interval(start, end));
                start = currentInterval.start;
                end = currentInterval.end;
            } else {
                end = Math.max(currentInterval.end, end);
            }
        }
        mergedIntervals.add(new Interval(start, end));
        return mergedIntervals;
    }

    private static double getXCoordinate(Point point, double slope) {
        if (slope == Double.POSITIVE_INFINITY) {
            return point.x;
        } else {
            return point.x - point.y / slope;
        }
    }

    private static double distanceBetweenPoints(Point point1, Point point2) {
        return Math.sqrt(Math.pow(point1.x - point2.x, 2) + Math.pow(point1.y - point2.y, 2));
    }

    private static double computeAngleGivenOppositeHypotenuse(double oppositeSide, double hypotenuse) {
        return Math.toDegrees(Math.asin(oppositeSide / hypotenuse));
    }

    private static Vector scale(Vector vector, double size) {
        return new Vector(vector.x * size, vector.y * size);
    }

    private static Vector rotateVector(Vector vector, double degrees) {
        double radians = Math.toRadians(degrees);
        double rotatedX = vector.x * Math.cos(radians) - vector.y * Math.sin(radians);
        double rotatedY = vector.x * Math.sin(radians) + vector.y * Math.cos(radians);
        return new Vector(rotatedX, rotatedY);
    }

    private static Point translatePoint(Point point, Vector vector) {
        return new Point(point.x + vector.x, point.y + vector.y);
    }

    private static double computeLineSlope(Point start, Point end) {
        if (Math.abs(start.x - end.x) < EPSILON) { // Vertical line
            return Double.POSITIVE_INFINITY;
        } else {
            return (end.y - start.y) / (end.x - start.x);
        }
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