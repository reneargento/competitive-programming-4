package chapter7.section2.e.triangles.plus.circles;

import java.io.*;
import java.util.StringTokenizer;

/**
 * Created by Rene Argento on 30/12/2026.
 */
public class PolygonalPark {

    public static void main(String[] args) throws IOException {
        FastReader.init();
        OutputWriter outputWriter = new OutputWriter(System.out);
        int tests = FastReader.nextInt();

        for (int t = 0; t < tests; t++) {
            int houses = FastReader.nextInt();
            int width = 0;
            int height = 0;
            int currentLength = 0;
            int cornersChecked = 0;
            double housesArea = 0;

            for (int i = 0; i < houses; i++) {
                String type = FastReader.next();
                int length = FastReader.nextInt();
                currentLength += length;

                if (type.equals("C")) {
                    cornersChecked++;
                    if (cornersChecked == 2) {
                        width = currentLength;
                        currentLength = length;
                    } else if (cornersChecked == 3) {
                        height = currentLength;
                    }
                    housesArea += length * length;
                } else if (type.equals("S")) {
                    housesArea += length * length;
                } else {
                    double halfLength = length / 2.0;
                    double triangleHeight = Math.sqrt(length * length - halfLength * halfLength);
                    housesArea += (triangleHeight * length) / 2;
                }
            }

            double totalArea = width * height;
            double parkArea = totalArea - housesArea;
            outputWriter.printLine(String.format("%.4f", parkArea));
        }
        outputWriter.flush();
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