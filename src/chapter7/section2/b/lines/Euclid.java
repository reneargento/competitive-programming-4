package chapter7.section2.b.lines;

import java.io.*;
import java.util.StringTokenizer;

/**
 * Created by Rene Argento on 01/12/2026.
 */
public class Euclid {

    private static class Point {
        double x;
        double y;

        public Point(double x, double y) {
            this.x = x;
            this.y = y;
        }
    }

    private static class Result {
        Point pointG;
        Point pointH;

        public Result(Point pointG, Point pointH) {
            this.pointG = pointG;
            this.pointH = pointH;
        }
    }

    public static void main(String[] args) throws IOException {
        FastReader.init();
        OutputWriter outputWriter = new OutputWriter(System.out);

        double xa = FastReader.nextDouble();
        double ya = FastReader.nextDouble();
        double xb = FastReader.nextDouble();
        double yb = FastReader.nextDouble();
        double xc = FastReader.nextDouble();
        double yc = FastReader.nextDouble();
        double xd = FastReader.nextDouble();
        double yd = FastReader.nextDouble();
        double xe = FastReader.nextDouble();
        double ye = FastReader.nextDouble();
        double xf = FastReader.nextDouble();
        double yf = FastReader.nextDouble();

        while (xa != 0 || ya != 0
                || xb != 0 || yb != 0
                || xc != 0 || yc != 0
                || xd != 0 || yd != 0
                || xe != 0 || ye != 0
                || xf != 0 || yf != 0) {
            Result result = computePoints(new Point(xa, ya), new Point(xb, yb), new Point(xc, yc), new Point(xd, yd),
                    new Point(xe, ye), new Point(xf, yf));
            outputWriter.printLine(String.format("%.3f %.3f %.3f %.3f", result.pointG.x, result.pointG.y,
                    result.pointH.x, result.pointH.y));

            xa = FastReader.nextDouble();
            ya = FastReader.nextDouble();
            xb = FastReader.nextDouble();
            yb = FastReader.nextDouble();
            xc = FastReader.nextDouble();
            yc = FastReader.nextDouble();
            xd = FastReader.nextDouble();
            yd = FastReader.nextDouble();
            xe = FastReader.nextDouble();
            ye = FastReader.nextDouble();
            xf = FastReader.nextDouble();
            yf = FastReader.nextDouble();
        }
        outputWriter.flush();
    }

    private static Result computePoints(Point pointA, Point pointB, Point pointC, Point pointD, Point pointE,
                                        Point pointF) {
        double targetArea = triangleArea(pointD, pointE, pointF);
        double maxArea = parallelogramArea(pointC, pointA, pointB);
        double ratio = targetArea / maxArea;

        double hx = pointA.x + ratio * (pointC.x - pointA.x);
        double hy = pointA.y + ratio * (pointC.y - pointA.y);
        Point pointH = new Point(hx, hy);
        Point pointG = compute4thPoint(pointH, pointA, pointB);
        return new Result(pointG, pointH);
    }

    private static double triangleArea(Point pointD, Point pointE, Point pointF) {
        double edgeLength1 = distanceBetweenPoints(pointD, pointE);
        double edgeLength2 = distanceBetweenPoints(pointD, pointF);
        double edgeLength3 = distanceBetweenPoints(pointE, pointF);
        return triangleArea(edgeLength1, edgeLength2, edgeLength3);
    }

    private static double triangleArea(double edgeLength1, double edgeLength2, double edgeLength3) {
        double semiPerimeter = (edgeLength1 + edgeLength2 + edgeLength3) / 2;
        return Math.sqrt(semiPerimeter * (semiPerimeter - edgeLength1)
                * (semiPerimeter - edgeLength2)
                * (semiPerimeter - edgeLength3));
    }

    private static double distanceBetweenPoints(Point point1, Point point2) {
        return Math.sqrt(Math.pow(point1.x - point2.x, 2) + Math.pow(point1.y - point2.y, 2));
    }

    private static double parallelogramArea(Point pointA, Point pointB, Point pointC) {
        double ux = pointA.x - pointB.x;
        double uy = pointA.y - pointB.y;

        double vx = pointC.x - pointB.x;
        double vy = pointC.y - pointB.y;
        // Cross-product
        return Math.abs(ux * vy - vx * uy);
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
            while (!tokenizer.hasMoreTokens()) {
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