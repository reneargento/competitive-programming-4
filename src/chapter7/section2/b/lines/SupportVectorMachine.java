package chapter7.section2.b.lines;

import java.io.*;
import java.util.StringTokenizer;

/**
 * Created by Rene Argento on 04/12/2026.
 */
public class SupportVectorMachine {

    public static void main(String[] args) throws IOException {
        FastReader.init();
        OutputWriter outputWriter = new OutputWriter(System.out);
        int n = FastReader.nextInt();

        double[] w = new double[n];
        for (int i = 0; i < w.length; i++) {
            w[i] = FastReader.nextDouble();
        }
        double b = FastReader.nextDouble();

        String line = FastReader.getLine();
        while (line != null) {
            String[] data = line.split(" ");
            double[] query = new double[data.length];
            for (int i = 0; i < query.length; i++) {
                query[i] = Double.parseDouble(data[i]);
            }

            double dx = computeDx(w, b, query);
            outputWriter.printLine(dx);
            line = FastReader.getLine();
        }
        outputWriter.flush();
    }

    private static double computeDx(double[] w, double b, double[] query) {
        double vectorInnerProduct = computeInnerProduct(w, query);
        double wInnerProduct = computeInnerProduct(w, w);
        double vectorLength = Math.sqrt(wInnerProduct);
        return (vectorInnerProduct + b) / vectorLength;
    }

    private static double computeInnerProduct(double[] values1, double[] values2) {
        double innerProduct = 0;
        for (int i = 0; i < values1.length; i++) {
            innerProduct += values1[i] * values2[i];
        }
        return innerProduct;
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