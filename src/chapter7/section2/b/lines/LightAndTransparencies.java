package chapter7.section2.b.lines;

import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.StringTokenizer;

/**
 * Created by Rene Argento on 01/12/2026.
 */
public class LightAndTransparencies {

    private static class Point implements Comparable<Point> {
        double x;
        double transparencyCoefficient;

        public Point(double x, double transparencyCoefficient) {
            this.x = x;
            this.transparencyCoefficient = transparencyCoefficient;
        }

        @Override
        public int compareTo(Point other) {
            return Double.compare(x, other.x);
        }
    }

    private static class ProjectedSegment {
        double startX;
        double endX;
        double percentageOfLight;

        public ProjectedSegment(double startX, double endX, double percentageOfLight) {
            this.startX = startX;
            this.endX = endX;
            this.percentageOfLight = percentageOfLight;
        }

        @Override
        public String toString() {
            String segmentData;
            if (startX == Double.NEGATIVE_INFINITY) {
                segmentData = "-inf";
            } else {
                segmentData = String.format("%.3f", startX);
            }
            if (endX == Double.POSITIVE_INFINITY) {
                segmentData += " +inf";
            } else {
                segmentData += String.format(" %.3f", endX);
            }
            segmentData += String.format(" %.3f", percentageOfLight);
            return segmentData;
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
            int lineSegments = FastReader.nextInt();
            Point[] points = new Point[2 * lineSegments];
            int pointIndex = 0;

            for (int i = 0; i < lineSegments; i++) {
                double point1X = FastReader.nextDouble();
                FastReader.nextDouble();
                double point2X = FastReader.nextDouble();
                FastReader.nextDouble();
                double transparencyCoefficient = FastReader.nextDouble();

                double minX = Math.min(point1X, point2X);
                double maxX = Math.max(point1X, point2X);
                points[pointIndex++] = new Point(minX, transparencyCoefficient);
                points[pointIndex++] = new Point(maxX, -transparencyCoefficient);
            }

            List<ProjectedSegment> projectedSegments = computeProjectedSegments(points);
            outputWriter.printLine(projectedSegments.size());
            for (ProjectedSegment projectedSegment : projectedSegments) {
                outputWriter.printLine(projectedSegment);
            }
        }
        outputWriter.flush();
    }

    private static List<ProjectedSegment> computeProjectedSegments(Point[] points) {
        List<ProjectedSegment> projectedSegments = new ArrayList<>();
        Arrays.sort(points);

        double currentTransparencyCoefficient = 1.0;
        projectedSegments.add(new ProjectedSegment(Double.NEGATIVE_INFINITY, points[0].x, 1.0));
        for (int i = 1; i < points.length; i++) {
            double startX = points[i - 1].x;
            double endX = points[i].x;

            if (points[i - 1].transparencyCoefficient > 0) {
                currentTransparencyCoefficient *= points[i - 1].transparencyCoefficient;
            } else {
                currentTransparencyCoefficient /= -points[i - 1].transparencyCoefficient;
            }
            projectedSegments.add(new ProjectedSegment(startX, endX, currentTransparencyCoefficient));
        }
        projectedSegments.add(new ProjectedSegment(points[points.length - 1].x, Double.POSITIVE_INFINITY, 1.0));
        return projectedSegments;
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