package chapter7.section2.c.circles.only;

import java.io.*;
import java.util.StringTokenizer;

/**
 * Created by Rene Argento on 14/12/2026.
 */
public class TenSixTwo {

    private static class Result {
        double redArea;
        double greenArea;

        public Result(double redArea, double greenArea) {
            this.redArea = redArea;
            this.greenArea = greenArea;
        }
    }

    public static void main(String[] args) throws IOException {
        FastReader.init();
        OutputWriter outputWriter = new OutputWriter(System.out);
        int tests = FastReader.nextInt();

        for (int t = 0; t < tests; t++) {
            int length = FastReader.nextInt();
            Result result = computeAreas(length);
            outputWriter.printLine(String.format("%.2f %.2f", result.redArea, result.greenArea));
        }
        outputWriter.flush();
    }

    private static Result computeAreas(int length) {
        double width = (6 * length) / 10.0;
        double radius = length / 5.0;

        double rectangleArea = length * width;
        double redArea = Math.PI * radius * radius;
        double greenArea = rectangleArea - redArea;
        return new Result(redArea, greenArea);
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