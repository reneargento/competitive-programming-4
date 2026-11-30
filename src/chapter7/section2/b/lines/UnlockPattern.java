package chapter7.section2.b.lines;

import java.io.*;
import java.util.StringTokenizer;

/**
 * Created by Rene Argento on 28/11/2026.
 */
public class UnlockPattern {

    private static class Cell {
        int row;
        int column;

        public Cell(int row, int column) {
            this.row = row;
            this.column = column;
        }
    }

    public static void main(String[] args) throws IOException {
        FastReader.init();
        OutputWriter outputWriter = new OutputWriter(System.out);

        int[][] digits = new int[3][3];
        for (int row = 0; row < digits.length; row++) {
            for (int column = 0; column < digits[row].length; column++) {
                digits[row][column] = FastReader.nextInt();
            }
        }

        double patternLength = computePatternLength(digits);
        outputWriter.printLine(patternLength);
        outputWriter.flush();
    }

    private static double computePatternLength(int[][] digits) {
        double patternLength = 0;
        for (int currentDigit = 1; currentDigit <= 8; currentDigit++) {
            patternLength += computePartialStroke(digits, currentDigit);
        }
        return patternLength;
    }

    private static double computePartialStroke(int[][] digits, int currentDigit) {
        Cell location1 = getDigitLocation(digits, currentDigit);
        Cell location2 = getDigitLocation(digits, currentDigit + 1);
        return distanceBetweenPoints(location1, location2);
    }

    private static Cell getDigitLocation(int[][] digits, int digit) {
        for (int row = 0; row < digits.length; row++) {
            for (int column = 0; column < digits[row].length; column++) {
                if (digits[row][column] == digit) {
                    return new Cell(row, column);
                }
            }
        }
        return null;
    }

    private static double distanceBetweenPoints(Cell point1, Cell point2) {
        return Math.sqrt(Math.pow(point1.row - point2.row, 2) + Math.pow(point1.column - point2.column, 2));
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