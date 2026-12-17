package chapter7.section2.c.circles.only;

import java.io.*;
import java.util.StringTokenizer;

/**
 * Created by Rene Argento on 15/12/2026.
 */
public class Darts {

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
            Point[] points = new Point[FastReader.nextInt()];
            for (int i = 0; i < points.length; i++) {
                points[i] = new Point(FastReader.nextInt(), FastReader.nextInt());
            }
            int score = computeScore(points);
            outputWriter.printLine(score);
        }
        outputWriter.flush();
    }

    private static int computeScore(Point[] points) {
        int score = 0;

        for (Point point : points) {
            double distanceFromCenter = distanceFromCenter(point.x, point.y);
            if (distanceFromCenter == 0) {
                score += 10;
            } else if (distanceFromCenter <= 200) {
                score += (11 - (int) Math.ceil(distanceFromCenter / 20));
            }
        }
        return score;
    }

    public static double distanceFromCenter(double x1, double y1) {
        return Math.sqrt(x1 * x1 + y1 * y1);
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