package chapter7.section2.c.circles.only;

import java.io.*;
import java.util.StringTokenizer;

/**
 * Created by Rene Argento on 16/12/2026.
 */
public class RacingAroundTheAlphabet {

    public static void main(String[] args) throws IOException {
        FastReader.init();
        OutputWriter outputWriter = new OutputWriter(System.out);
        int tests = FastReader.nextInt();

        for (int t = 0; t < tests; t++) {
            String aphorism = FastReader.getLine();
            double time = computeTime(aphorism);
            outputWriter.printLine(time);
        }
        outputWriter.flush();
    }

    private static double computeTime(String aphorism) {
        double time = 1;
        double angle = 360 / 28.0;
        double arcLength = arcLength(angle, 30);

        for (int i = 0; i < aphorism.length() - 1; i++) {
            char symbol1 = aphorism.charAt(i);
            char symbol2 = aphorism.charAt(i + 1);
            time += getTimeBetweenStops(symbol1, symbol2, arcLength) + 1;
        }
        return time;
    }

    private static double getTimeBetweenStops(char symbol1, char symbol2, double arcLength) {
        int location1 = getSymbolLocation(symbol1);
        int location2 = getSymbolLocation(symbol2);

        int distance1 = Math.abs(location1 - location2);
        int distance2;
        if (location1 > location2) {
            distance2 = (28 - location1) + location2;
        } else {
            distance2 = location1 + (28 - location2);
        }
        double minDistance = Math.min(distance1, distance2) * arcLength;
        return minDistance / 15.0;
    }

    private static int getSymbolLocation(char symbol) {
        if (symbol == ' ') {
            return 26;
        }
        if (symbol == '\'') {
            return 27;
        }
        return symbol - 'A';
    }

    private static double arcLength(double angle, double radius) {
        return 2 * Math.PI * radius * angle / 360.0;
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