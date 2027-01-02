package chapter7.section2.e.triangles.plus.circles;

import java.io.*;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.StringTokenizer;

/**
 * Created by Rene Argento on 31/12/2026.
 */
public class StickySituation {

    public static void main(String[] args) throws IOException {
        FastReader.init();
        OutputWriter outputWriter = new OutputWriter(System.out);

        BigInteger[] stickLengths = new BigInteger[FastReader.nextInt()];
        for (int i = 0; i < stickLengths.length; i++) {
            stickLengths[i] = new BigInteger(FastReader.next());
        }

        String result = canMakeTriangle(stickLengths);
        outputWriter.printLine(result);
        outputWriter.flush();
    }

    private static String canMakeTriangle(BigInteger[] stickLengths) {
        Arrays.sort(stickLengths);
        for (int i = 0; i < stickLengths.length - 2; i++) {
            BigInteger sumSideAB = stickLengths[i].add(stickLengths[i + 1]);
            BigInteger sumSideBC = stickLengths[i + 1].add(stickLengths[i + 2]);
            BigInteger sumSideCA = stickLengths[i + 2].add(stickLengths[i]);

            if (stickLengths[i].compareTo(sumSideBC) < 0
                    && stickLengths[i + 1].compareTo(sumSideCA) < 0
                    && stickLengths[i + 2].compareTo(sumSideAB) < 0) {
                return "possible";
            }
        }
        return "impossible";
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