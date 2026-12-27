package chapter7.section2.d.triangles.trigonometry;

import java.io.*;
import java.util.StringTokenizer;

/**
 * Created by Rene Argento on 25/12/2026.
 */
public class TheLaurelHardyStory {

    public static void main(String[] args) throws IOException {
        FastReader.init();
        OutputWriter outputWriter = new OutputWriter(System.out);
        int tests = FastReader.nextInt();

        for (int t = 1; t <= tests; t++) {
            int radius = FastReader.nextInt();
            int d = FastReader.nextInt();
            int h1 = FastReader.nextInt();
            double h2 = computeH2(radius, d, h1);
            outputWriter.printLine(String.format("Case %d: %.4f", t, h2));
        }
        outputWriter.flush();
    }

    private static double computeH2(int radius, int d, int h1) {
        double angle1 = computeAngleGivenAdjacentHypotenuse(radius - d, radius);
        double angle2 = computeAngleGivenAdjacentHypotenuse(radius - h1, radius);
        double angle = angle1 - angle2;
        double verticalHeightE = radius - (radius - d) * Math.cos(angle);
        return 2 * verticalHeightE - h1;
    }

    private static double computeAngleGivenAdjacentHypotenuse(double adjacentSide, double hypotenuse) {
        return Math.acos(adjacentSide / hypotenuse);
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