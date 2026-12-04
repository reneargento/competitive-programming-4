package chapter7.section2.b.lines;

import java.io.*;
import java.util.StringTokenizer;

/**
 * Created by Rene Argento on 03/12/2026.
 */
public class AnEasyTask {

    private static class Point {
        double x;
        double y;


        public Point(double x, double y) {
            this.x = x;
            this.y = y;
        }
    }

    private static class Line {
        double a;
        double b;
        double c;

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

        int a1 = FastReader.nextInt();
        int b1 = FastReader.nextInt();
        int c1 = FastReader.nextInt();
        int a2 = FastReader.nextInt();
        int b2 = FastReader.nextInt();
        int c2 = FastReader.nextInt();

        while (a1 != 0 || b1 != 0 || c1 != 0 || a2 != 0 || b2 != 0 || c2 != 0) {
            Line line1 = new Line(a1, b1, -c1);
            Line line2 = new Line(a2, b2, -c2);
            Point intersection = intersection(line1, line2);
            if (intersection == null) {
                outputWriter.printLine("No fixed point exists.");
            } else {
                outputWriter.printLine(String.format("The fixed point is at %.2f %.2f.", intersection.x,
                        intersection.y));
            }

            a1 = FastReader.nextInt();
            b1 = FastReader.nextInt();
            c1 = FastReader.nextInt();
            a2 = FastReader.nextInt();
            b2 = FastReader.nextInt();
            c2 = FastReader.nextInt();
        }
        outputWriter.flush();
    }

    private static Point intersection(Line line1, Line line2) {
        if (areLinesParallel(line1, line2)) {
            return null;
        }

        // Solve system of 2 linear algebraic equations with 2 unknowns
        double pointX = (line2.b * line1.c - line1.b * line2.c) / (line2.a * line1.b - line1.a * line2.b);
        double pointY;

        // Special case: test for vertical line to avoid division by zero
        if (Math.abs(line1.b) > EPSILON) {
            pointY = -(line1.a * pointX + line1.c) / line1.b;
        } else {
            pointY = -(line2.a * pointX + line2.c) / line2.b;
        }
        return new Point(pointX, pointY);
    }

    private static boolean areLinesParallel(Line line1, Line line2) {
        return Math.abs(line1.a * line2.b
                - line2.a * line1.b) < EPSILON;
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