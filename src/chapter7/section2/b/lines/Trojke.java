package chapter7.section2.b.lines;

import java.io.*;
import java.util.*;

/**
 * Created by Rene Argento on 06/12/2026.
 */
public class Trojke {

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
    }

    private static final double EPSILON = 1E-9;

    public static void main(String[] args) throws IOException {
        FastReader.init();
        OutputWriter outputWriter = new OutputWriter(System.out);

        int dimension = FastReader.nextInt();
        List<Point> points = new ArrayList<>();
        String[][] grid = new String[dimension][dimension];

        for (int x = 0; x < grid.length; x++) {
            String values = FastReader.getLine();
            for (int y = 0; y < values.length(); y++) {
                if (values.charAt(y) != '.') {
                    points.add(new Point(x, y));
                }
            }
        }

        long triples = countTriples(points);
        outputWriter.printLine(triples);
        outputWriter.flush();
    }

    private static long countTriples(List<Point> points) {
        long triples = 0;

        for (int i = 0; i < points.size(); i++) {
            Point point = points.get(i);
            for (int j = i + 1; j < points.size(); j++) {
                Line line1 = pointsToLine(point, points.get(j));

                for (int k = j + 1; k < points.size(); k++) {
                    Line line2 = pointsToLine(point, points.get(k));
                    if (areLinesEquivalent(line1, line2)) {
                        triples++;
                    }
                }
            }
        }
        return triples;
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

    private static boolean areLinesEquivalent(Line line1, Line line2) {
        return Math.abs(line1.a - line2.a) < EPSILON
                && Math.abs(line1.b - line2.b) < EPSILON
                && Math.abs(line1.c - line2.c) < EPSILON;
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

        private static String getLine() throws IOException {
            return reader.readLine();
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