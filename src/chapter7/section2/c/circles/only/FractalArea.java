package chapter7.section2.c.circles.only;

import java.io.*;
import java.util.StringTokenizer;

/**
 * Created by Rene Argento on 15/12/2026.
 */
public class FractalArea {

    public static void main(String[] args) throws IOException {
        FastReader.init();
        OutputWriter outputWriter = new OutputWriter(System.out);
        int tests = FastReader.nextInt();

        for (int t = 0; t < tests; t++) {
            int radius = FastReader.nextInt();
            int iterations = FastReader.nextInt();
            double fractalArea = computeFractalArea(radius, iterations);
            outputWriter.printLine(fractalArea);
        }
        outputWriter.flush();
    }

    private static double computeFractalArea(double radius, int iterations) {
        double initialArea = Math.PI * radius * radius;
        double fractalArea = initialArea;

        if (iterations > 1) {
            fractalArea += initialArea;

            double contributionArea = initialArea;
            for (int i = 2; i < iterations; i++) {
                contributionArea *= 0.75;
                fractalArea += contributionArea;
            }
        }
        return fractalArea;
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