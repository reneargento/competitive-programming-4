package chapter7.section2.e.triangles.plus.circles;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

/**
 * Created by Rene Argento on 31/12/2026.
 */
public class CropTrianglesEasy {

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

        for (int t = 1; t <= tests; t++) {
            int numberOfTrees = FastReader.nextInt();
            long A = FastReader.nextInt();
            long B = FastReader.nextInt();
            long C = FastReader.nextInt();
            long D = FastReader.nextInt();
            long x0 = FastReader.nextInt();
            long y0 = FastReader.nextInt();
            long M = FastReader.nextInt();

            int triangles = computeTriangles(numberOfTrees, A, B, C, D, x0, y0, M);
            outputWriter.printLine(String.format("Case #%d: %d", t, triangles));
        }
        outputWriter.flush();
    }

    private static int computeTriangles(int numberOfTrees, long A, long B, long C, long D, long x0, long y0, long M) {
        int triangles = 0;
        List<Point> coordinates = computeCoordinates(numberOfTrees, A, B, C, D, x0, y0, M);

        for (int i = 0; i < coordinates.size(); i++) {
            Point coordinate1 = coordinates.get(i);
            for (int j = i + 1; j < coordinates.size(); j++) {
                Point coordinate2 = coordinates.get(j);
                for (int k = j + 1; k < coordinates.size(); k++) {
                    Point center = getCenter(coordinate1, coordinate2, coordinates.get(k));
                    if (center.x == (int) center.x
                            && center.y == (int) center.y) {
                        triangles++;
                    }
                }
            }
        }
        return triangles;
    }

    private static List<Point> computeCoordinates(int numberOfTrees, long A, long B, long C, long D, long x0, long y0,
                                                  long M) {
        List<Point> coordinates = new ArrayList<>();
        long x = x0;
        long y = y0;
        coordinates.add(new Point(x, y));

        for (int i = 1; i < numberOfTrees; i++) {
            x = (A * x + B) % M;
            y = (C * y + D) % M;
            coordinates.add(new Point(x, y));
        }
        return coordinates;
    }

    private static Point getCenter(Point coordinate1, Point coordinate2, Point coordinate3) {
        return new Point((coordinate1.x + coordinate2.x + coordinate3.x) / 3.0,
                (coordinate1.y + coordinate2.y + coordinate3.y) / 3.0);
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