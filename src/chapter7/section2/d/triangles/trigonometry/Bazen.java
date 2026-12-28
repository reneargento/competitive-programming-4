package chapter7.section2.d.triangles.trigonometry;

import java.io.*;
import java.util.StringTokenizer;

/**
 * Created by Rene Argento on 27/12/2026.
 */
public class Bazen {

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

        int x = FastReader.nextInt();
        int y = FastReader.nextInt();
        Point endpoint = computeEndpoint(x, y);
        outputWriter.printLine(String.format("%.2f %.2f", endpoint.x, endpoint.y));
        outputWriter.flush();
    }

    private static Point computeEndpoint(int x, int y) {
        double triangleArea = 250 * 250 / 2.0;

        if (x == 0) {
            if (y <= 125) {
                double xPrime = triangleArea / (250 - y);
                return new Point(xPrime, 250 - xPrime);
            } else {
                double xPrime = triangleArea / y;
                return new Point(xPrime, 0);
            }
        } else if (y == 0) {
            if (x <= 125) {
                double yPrime = triangleArea / (250 - x);
                return new Point(250 - yPrime, yPrime);
            } else {
                double yPrime = triangleArea / x;
                return new Point(0, yPrime);
            }
        } else {
            if (x >= y) {
                double height = triangleArea / x;
                double yPrime = 250 - height;
                return new Point(0, yPrime);
            } else {
                double base = triangleArea / y;
                double xPrime = 250 - base;
                return new Point(xPrime, 0);
            }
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