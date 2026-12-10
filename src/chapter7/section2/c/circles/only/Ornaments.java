package chapter7.section2.c.circles.only;

import java.io.*;
import java.util.StringTokenizer;

/**
 * Created by Rene Argento on 09/12/2026.
 */
public class Ornaments {

    public static void main(String[] args) throws IOException {
        FastReader.init();
        OutputWriter outputWriter = new OutputWriter(System.out);

        int radius = FastReader.nextInt();
        int height = FastReader.nextInt();
        int excessPercentage = FastReader.nextInt();

        while (radius != 0 || height != 0 || excessPercentage != 0) {
            double stringLength = computeStringLength(radius, height, excessPercentage);
            outputWriter.printLine(String.format("%.2f", stringLength));

            radius = FastReader.nextInt();
            height = FastReader.nextInt();
            excessPercentage = FastReader.nextInt();
        }
        outputWriter.flush();
    }

    private static double computeStringLength(int radius, int height, int excessPercentage) {
        double diagonalLength = Math.sqrt(height * height - radius * radius);
        double angle = Math.asin(radius / (double) height);

        double stringLength = diagonalLength * 2 + radius * (Math.PI + 2 * angle);

        double percentageMultiplier = 1 + excessPercentage / 100.0;
        return stringLength * percentageMultiplier;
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