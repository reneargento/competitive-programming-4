package chapter7.section2.c.circles.only;

import java.io.*;
import java.util.StringTokenizer;

/**
 * Created by Rene Argento on 16/12/2026.
 */
public class PizzaCrust {

    public static void main(String[] args) throws IOException {
        FastReader.init();
        OutputWriter outputWriter = new OutputWriter(System.out);

        int radius = FastReader.nextInt();
        int crustCm = FastReader.nextInt();
        double cheesePercentage = computeCheesePercentage(radius, crustCm);
        outputWriter.printLine(cheesePercentage);
        outputWriter.flush();
    }

    private static double computeCheesePercentage(int radius, int crustCm) {
        double pizzaArea = Math.PI * radius * radius;
        double pizzaNoCrustRadius = radius - crustCm;
        double pizzaNoCrustArea = Math.PI * pizzaNoCrustRadius * pizzaNoCrustRadius;
        return (pizzaNoCrustArea / pizzaArea) * 100;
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