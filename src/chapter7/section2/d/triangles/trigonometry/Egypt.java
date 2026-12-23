package chapter7.section2.d.triangles.trigonometry;

import java.io.*;
import java.util.StringTokenizer;

/**
 * Created by Rene Argento on 18/12/2026.
 */
public class Egypt {

    public static void main(String[] args) throws IOException {
        FastReader.init();
        OutputWriter outputWriter = new OutputWriter(System.out);

        int side1 = FastReader.nextInt();
        int side2 = FastReader.nextInt();
        int side3 = FastReader.nextInt();

        while (side1 != 0 || side2 != 0 || side3 != 0) {
            String result = isRightTriangle(side1, side2, side3);
            outputWriter.printLine(result);

            side1 = FastReader.nextInt();
            side2 = FastReader.nextInt();
            side3 = FastReader.nextInt();
        }
        outputWriter.flush();
    }

    private static String isRightTriangle(int side1, int side2, int side3) {
        int longestSide;
        int otherSide1;
        int otherSide2;

        if (side1 >= side2 && side1 >= side3) {
            longestSide = side1;
            otherSide1 = side2;
            otherSide2 = side3;
        } else if (side2 >= side1 && side2 >= side3) {
            longestSide = side2;
            otherSide1 = side1;
            otherSide2 = side3;
        } else {
            longestSide = side3;
            otherSide1 = side1;
            otherSide2 = side2;
        }
        return longestSide * longestSide == (otherSide1 * otherSide1) + (otherSide2 * otherSide2) ? "right" : "wrong";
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