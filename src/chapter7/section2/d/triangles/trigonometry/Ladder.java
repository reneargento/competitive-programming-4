package chapter7.section2.d.triangles.trigonometry;

import java.io.*;
import java.util.StringTokenizer;

/**
 * Created by Rene Argento on 27/12/2026.
 */
public class Ladder {

    public static void main(String[] args) throws IOException {
        FastReader.init();
        OutputWriter outputWriter = new OutputWriter(System.out);

        int height = FastReader.nextInt();
        int angleInDegrees = FastReader.nextInt();

        int ladderLength = computeLadderLength(height, angleInDegrees);
        outputWriter.printLine(ladderLength);
        outputWriter.flush();
    }

    private static int computeLadderLength(int height, int angleInDegrees) {
        double ladderLength = computeHypotenuseLengthGivenOppositeSide(height, angleInDegrees);
        return (int) Math.ceil(ladderLength);
    }

    private static double computeHypotenuseLengthGivenOppositeSide(double opposideSide, double angleInDegrees) {
        return opposideSide / Math.sin(Math.toRadians(angleInDegrees));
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