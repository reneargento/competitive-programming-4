package chapter7.section2.c.circles.only;

import java.io.*;
import java.util.StringTokenizer;

/**
 * Created by Rene Argento on 08/12/2026.
 */
public class BiggestSlice {

    public static void main(String[] args) throws IOException {
        FastReader.init();
        OutputWriter outputWriter = new OutputWriter(System.out);
        int tests = FastReader.nextInt();

        for (int t = 0; t < tests; t++) {
            int radius = FastReader.nextInt();
            int people = FastReader.nextInt();
            int degrees = FastReader.nextInt();
            int minutes = FastReader.nextInt();
            int seconds = FastReader.nextInt();

            double largestPizzaSliceArea = computeLargestPizzaSliceArea(radius, people, degrees, minutes, seconds);
            outputWriter.printLine(largestPizzaSliceArea);
        }
        outputWriter.flush();
    }

    private static double computeLargestPizzaSliceArea(int radius, int people, int degrees, int minutes, int seconds) {
        int fullCircleArcseconds = 360 * 3600;
        boolean[] cut = new boolean[fullCircleArcseconds];
        int degreesArcseconds = (degrees * 3600) + (minutes * 60) + seconds;

        int position = 0;
        for (int i = 0; i < people; i++) {
            if (cut[position]) {
                break;
            }
            cut[position] = true;
            position += degreesArcseconds;
            if (position >= cut.length) {
                position -= cut.length;
            }
        }

        int largestGap = getLargestGap(cut);
        double degreesInLargestSlice = largestGap / 3600.0;
        return sectorArea(degreesInLargestSlice, radius);
    }

    private static int getLargestGap(boolean[] cut) {
        int largestGap = 0;
        boolean isInsideGap = false;
        int gapStartPosition = 0;

        for (int i = 0; i < cut.length; i++) {
            if (cut[i]) {
                if (isInsideGap) {
                    int gapSize = i - gapStartPosition;
                    largestGap = Math.max(largestGap, gapSize);
                } else {
                    isInsideGap = true;
                }
                gapStartPosition = i;
            }
        }
        int gapSize = cut.length - gapStartPosition;
        largestGap = Math.max(largestGap, gapSize);
        return largestGap;
    }

    private static double sectorArea(double angle, double radius) {
        return Math.PI * radius * radius * angle / 360.0;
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