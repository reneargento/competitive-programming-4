package chapter7.section2.b.lines;

import java.io.*;
import java.util.Arrays;
import java.util.StringTokenizer;

/**
 * Created by Rene Argento on 30/11/2026.
 */
public class Platforme {

    private static class Platform implements Comparable<Platform> {
        int height;
        int xStart;
        int xEnd;

        public Platform(int height, int xStart, int xEnd) {
            this.height = height;
            this.xStart = xStart;
            this.xEnd = xEnd;
        }

        @Override
        public int compareTo(Platform other) {
            return Integer.compare(other.height, height);
        }
    }

    public static void main(String[] args) throws IOException {
        FastReader.init();
        OutputWriter outputWriter = new OutputWriter(System.out);

        Platform[] platforms = new Platform[FastReader.nextInt()];
        for (int i = 0; i < platforms.length; i++) {
            platforms[i] = new Platform(FastReader.nextInt(), FastReader.nextInt(), FastReader.nextInt());
        }

        int totalPillarLength = computeTotalPillarLength(platforms);
        outputWriter.printLine(totalPillarLength);
        outputWriter.flush();
    }

    private static int computeTotalPillarLength(Platform[] platforms) {
        int totalPillarLength = 0;
        Arrays.sort(platforms);

        for (int i = 0; i < platforms.length; i++) {
            int shortestPillarLengthLeft = platforms[i].height;
            int shortestPillarLengthRight = platforms[i].height;

            for (int j = i + 1; j < platforms.length; j++) {
                if (platforms[j].height < platforms[i].height) {
                    int heightDifference = platforms[i].height - platforms[j].height;

                    if (platforms[j].xStart <= platforms[i].xStart
                            && platforms[i].xStart < platforms[j].xEnd) {
                        shortestPillarLengthLeft = Math.min(shortestPillarLengthLeft, heightDifference);
                    }
                    if (platforms[j].xStart < platforms[i].xEnd
                            && platforms[i].xEnd <= platforms[j].xEnd) {
                        shortestPillarLengthRight = Math.min(shortestPillarLengthRight, heightDifference);
                    }
                }
            }
            totalPillarLength += shortestPillarLengthLeft;
            totalPillarLength += shortestPillarLengthRight;
        }
        return totalPillarLength;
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