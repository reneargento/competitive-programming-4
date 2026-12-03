package chapter7.section2.b.lines;

import java.io.*;
import java.util.Objects;
import java.util.StringTokenizer;

/**
 * Created by Rene Argento on 01/12/2026.
 */
public class FourthPoint {

    private static class Point {
        double x;
        double y;

        public Point(double x, double y) {
            this.x = x;
            this.y = y;
        }

        @Override
        public boolean equals(Object o) {
            if (o == null || getClass() != o.getClass()) return false;
            Point point = (Point) o;
            return Double.compare(x, point.x) == 0 && Double.compare(y, point.y) == 0;
        }

        @Override
        public int hashCode() {
            return Objects.hash(x, y);
        }
    }

    public static void main(String[] args) throws IOException {
        FastReader.init();
        OutputWriter outputWriter = new OutputWriter(System.out);

        // Adapted for possible input issues in the problem dataset
        while (true) {
            try {
                double pointAx = FastReader.nextDouble();
                double pointAy = FastReader.nextDouble();
                double pointBx = FastReader.nextDouble();
                double pointBy = FastReader.nextDouble();
                double pointCx = FastReader.nextDouble();
                double pointCy = FastReader.nextDouble();
                double pointDx = FastReader.nextDouble();
                double pointDy = FastReader.nextDouble();

                Point pointA = new Point(pointAx, pointAy);
                Point pointB = new Point(pointBx, pointBy);
                Point pointC = new Point(pointCx, pointCy);
                Point pointD = new Point(pointDx, pointDy);
                Point fourthPoint = compute4thPoint(pointA, pointB, pointC, pointD);
                outputWriter.printLine(String.format("%.3f %.3f", fourthPoint.x, fourthPoint.y));
            } catch (Exception e) {
                break;
            }
        }
        outputWriter.flush();
    }

    private static Point compute4thPoint(Point pointA, Point pointB, Point pointC, Point pointD) {
        if (pointA.equals(pointB)) {
            return compute4thPoint(pointC, pointA, pointD);
        } else if (pointA.equals(pointC)) {
            return compute4thPoint(pointB, pointA, pointD);
        } else if (pointA.equals(pointD)) {
            return compute4thPoint(pointB, pointA, pointC);
        } else if (pointB.equals(pointC)) {
            return compute4thPoint(pointA, pointB, pointD);
        } else if (pointB.equals(pointD)) {
            return compute4thPoint(pointA, pointB, pointC);
        } else {
            return compute4thPoint(pointA, pointC, pointD);
        }
    }

    private static Point compute4thPoint(Point pointA, Point pointB, Point pointC) {
        double x = pointA.x + pointC.x - pointB.x;
        double y = pointA.y + pointC.y - pointB.y;
        return new Point(x, y);
    }

    private static class FastReader {
        private static BufferedReader reader;
        private static StringTokenizer tokenizer;

        static void init() {
            reader = new BufferedReader(new InputStreamReader(System.in));
            tokenizer = new StringTokenizer("");
        }

        private static String next() throws IOException {
            while (!tokenizer.hasMoreTokens() ) {
                tokenizer = new StringTokenizer(reader.readLine());
            }
            return tokenizer.nextToken();
        }

        private static double nextDouble() throws IOException {
            return Double.parseDouble(next());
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