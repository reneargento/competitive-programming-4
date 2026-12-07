package chapter7.section2.b.lines;

import java.io.*;
import java.util.StringTokenizer;

/**
 * Created by Rene Argento on 05/12/2026.
 */
public class TriangleOrnaments {

    public static void main(String[] args) throws IOException {
        FastReader.init();
        OutputWriter outputWriter = new OutputWriter(System.out);

        double minimumRodSize = 0;
        int triangles = FastReader.nextInt();
        for (int i = 0; i < triangles; i++) {
            double sideA = FastReader.nextDouble();
            double sideB = FastReader.nextDouble();
            double sideC = FastReader.nextDouble();

            minimumRodSize += computeMinRodSize(sideA, sideB, sideC);
        }
        outputWriter.printLine(minimumRodSize);
        outputWriter.flush();
    }

    private static double computeMinRodSize(double sideA, double sideB, double sideC) {
        double projection = ((sideA * sideA) + (sideB * sideB) - (sideC * sideC)) / (2 * sideA);
        double height = Math.sqrt((sideB * sideB) - (projection * projection));
        double centroidDistance = Math.sqrt(
                (sideA + projection) * (sideA + projection)
                        + height * height);
        return 2 * sideA * height / centroidDistance;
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