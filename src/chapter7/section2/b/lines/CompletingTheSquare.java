package chapter7.section2.b.lines;

import java.io.*;
import java.util.StringTokenizer;

/**
 * Created by Rene Argento on 04/12/2026.
 */
public class CompletingTheSquare {

    private static class Point {
        int x;
        int y;

        public Point(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    public static void main(String[] args) throws IOException {
        FastReader.init();
        OutputWriter outputWriter = new OutputWriter(System.out);

        Point[] points = new Point[3];
        for (int i = 0; i < points.length; i++) {
            points[i] = new Point(FastReader.nextInt(), FastReader.nextInt());
        }

        Point fourthCorner = computeFourthCorner(points);
        outputWriter.printLine(fourthCorner.x + " " + fourthCorner.y);
        outputWriter.flush();
    }

    private static Point computeFourthCorner(Point[] points) {
        double highestDistance = 0;
        int oppositeCornerIndex1 = 0;
        int oppositeCornerIndex2 = 0;

        for (int i = 0; i < points.length; i++) {
            for (int j = i + 1; j < points.length; j++) {
                double distance = distanceBetweenPoints(points[i], points[j]);
                if (distance > highestDistance) {
                    highestDistance = distance;
                    oppositeCornerIndex1 = i;
                    oppositeCornerIndex2 = j;
                }
            }
        }

        int nonOppositeCorner = getNonOppositeCorner(oppositeCornerIndex1, oppositeCornerIndex2);
        int deltaX = points[oppositeCornerIndex1].x - points[nonOppositeCorner].x;
        int deltaY = points[oppositeCornerIndex1].y - points[nonOppositeCorner].y;
        int fourthCornerX = points[oppositeCornerIndex2].x + deltaX;
        int fourthCornerY = points[oppositeCornerIndex2].y + deltaY;
        return new Point(fourthCornerX, fourthCornerY);
    }

    private static double distanceBetweenPoints(Point point1, Point point2) {
        return Math.sqrt(Math.pow(point1.x - point2.x, 2) + Math.pow(point1.y - point2.y, 2));
    }

    private static int getNonOppositeCorner(int oppositeCornerIndex1, int oppositeCornerIndex2) {
        if (oppositeCornerIndex1 != 0 && oppositeCornerIndex2 != 0) {
            return 0;
        } else if (oppositeCornerIndex1 != 1 && oppositeCornerIndex2 != 1) {
            return 1;
        }
        return 2;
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