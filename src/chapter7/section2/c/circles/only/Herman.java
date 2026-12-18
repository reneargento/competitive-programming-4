package chapter7.section2.c.circles.only;

import java.io.*;
import java.util.StringTokenizer;

/**
 * Created by Rene Argento on 16/12/2026.
 */
public class Herman {

    private static class Result {
        double euclideanArea;
        double taxicabArea;

        public Result(double euclideanArea, double taxicabArea) {
            this.euclideanArea = euclideanArea;
            this.taxicabArea = taxicabArea;
        }
    }

    public static void main(String[] args) throws IOException {
        FastReader.init();
        OutputWriter outputWriter = new OutputWriter(System.out);

        double radius = FastReader.nextDouble();
        Result result = computeAreas(radius);
        outputWriter.printLine(result.euclideanArea);
        outputWriter.printLine(result.taxicabArea);
        outputWriter.flush();
    }

    private static Result computeAreas(double radius) {
        double euclideanArea = Math.PI * radius * radius;
        double taxicabArea = 2 * radius * radius;
        return new Result(euclideanArea, taxicabArea);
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