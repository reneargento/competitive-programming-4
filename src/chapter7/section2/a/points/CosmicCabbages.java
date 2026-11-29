package chapter7.section2.a.points;

import java.io.*;
import java.util.Arrays;
import java.util.StringTokenizer;

/**
 * Created by Rene Argento on 27/11/2026.
 */
public class CosmicCabbages {

    private static class Coordinate {
        int x;
        int y;
        int z;

        public Coordinate(int x, int y, int z) {
            this.x = x;
            this.y = y;
            this.z = z;
        }
    }

    public static void main(String[] args) throws IOException {
        FastReader.init();
        OutputWriter outputWriter = new OutputWriter(System.out);
        int tests = FastReader.nextInt();

        for (int t = 1; t <= tests; t++) {
            Coordinate[] coordinates = new Coordinate[FastReader.nextInt()];
            for (int i = 0; i < coordinates.length; i++) {
                coordinates[i] = new Coordinate(FastReader.nextInt(), FastReader.nextInt(), FastReader.nextInt());
            }
            long maxCosmicDistance = computeMaxCosmicDistance(coordinates);
            outputWriter.printLine(String.format("Case #%d: %d", t, maxCosmicDistance));
        }
        outputWriter.flush();
    }

    private static long computeMaxCosmicDistance(Coordinate[] coordinates) {
        long[] minValues = new long[8];
        long[] maxValues = new long[8];
        Arrays.fill(minValues, Long.MAX_VALUE);
        Arrays.fill(maxValues, Long.MIN_VALUE);

        for (Coordinate coordinate : coordinates) {
            for (int mask = 0; mask < 8; mask++) {
                long value = (mask & 1) == 0 ? coordinate.x : -coordinate.x;
                value += (mask & 2) == 0 ? coordinate.y : -coordinate.y;
                value += (mask & 4) == 0 ? coordinate.z : -coordinate.z;

                minValues[mask] = Math.min(minValues[mask], value);
                maxValues[mask] = Math.max(maxValues[mask], value);
            }
        }

        long maxCosmicDistance = 0;
        for (int mask = 0; mask < minValues.length; mask++) {
            long cosmicDistance = maxValues[mask] - minValues[mask];
            maxCosmicDistance = Math.max(maxCosmicDistance, cosmicDistance);
        }
        return maxCosmicDistance;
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