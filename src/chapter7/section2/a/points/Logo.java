package chapter7.section2.a.points;

import java.io.*;
import java.util.StringTokenizer;

/**
 * Created by Rene Argento on 27/11/2026.
 */
public class Logo {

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
            int commands = FastReader.nextInt();
            Point point = new Point(0, 0);
            double angle = 0;

            for (int i = 0; i < commands; i++) {
                String command = FastReader.next();
                int value = FastReader.nextInt();

                if (command.equals("lt")) {
                    angle += value;
                } else if (command.equals("rt")) {
                    angle -= value;
                } else {
                    point = move(point, angle, command, value);
                }
            }
            double distanceFromOrigin = distanceBetweenPoints(point.x, point.y, 0, 0);
            int roundedDistance = (int) Math.round(distanceFromOrigin);
            outputWriter.printLine(roundedDistance);
        }
        outputWriter.flush();
    }

    private static Point move(Point point, double angle, String command, int length) {
        if (command.equals("bk")) {
            length = -length;
        }
        Point deltaPoint = computeCartesianCoordinates(length, angle);
        return new Point(point.x + deltaPoint.x, point.y + deltaPoint.y);
    }

    private static Point computeCartesianCoordinates(double radius, double angle) {
        double x = radius * Math.cos(Math.toRadians(angle));
        double y = radius * Math.sin(Math.toRadians(angle));
        return new Point(x, y);
    }

    private static double distanceBetweenPoints(double x1, double y1, double x2, double y2) {
        return Math.sqrt(Math.pow(x1 - x2, 2) + Math.pow(y1 - y2, 2));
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