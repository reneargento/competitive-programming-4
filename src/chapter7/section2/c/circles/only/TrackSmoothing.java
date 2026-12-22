package chapter7.section2.c.circles.only;

import java.io.*;
import java.util.StringTokenizer;

/**
 * Created by Rene Argento on 17/12/2026.
 */
public class TrackSmoothing {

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
        int tests = FastReader.nextInt();

        for (int t = 0; t < tests; t++) {
            int minimumRadius = FastReader.nextInt();
            Point[] points = new Point[FastReader.nextInt() + 1];
            for (int i = 0; i < points.length - 1; i++) {
                points[i] = new Point(FastReader.nextInt(), FastReader.nextInt());
            }
            points[points.length - 1] = points[0];

            double scalingFactor = computeScalingFactor(minimumRadius, points);
            if (scalingFactor < 0) {
                outputWriter.printLine("Not possible");
            } else {
                outputWriter.printLine(scalingFactor);
            }
        }
        outputWriter.flush();
    }

    private static double computeScalingFactor(int minimumRadius, Point[] points) {
        double polygonPerimeter = perimeter(points);
        return (polygonPerimeter - 2 * Math.PI * minimumRadius) / polygonPerimeter;
    }

    private static double perimeter(Point[] points) {
        double perimeter = 0;
        for (int i = 0; i < points.length - 1; i++) {
            perimeter += distanceBetweenPoints(points[i], points[i + 1]);
        }
        return perimeter;
    }

    private static double distanceBetweenPoints(Point point1, Point point2) {
        return Math.sqrt(Math.pow(point1.x - point2.x, 2) + Math.pow(point1.y - point2.y, 2));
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