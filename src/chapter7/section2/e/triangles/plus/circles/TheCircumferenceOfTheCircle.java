package chapter7.section2.e.triangles.plus.circles;

import java.io.*;

/**
 * Created by Rene Argento on 29/12/2026.
 */
public class TheCircumferenceOfTheCircle {

    private static class Point {
        double x;
        double y;

        public Point(double x, double y) {
            this.x = x;
            this.y = y;
        }
    }

    public static void main(String[] args) throws IOException {
        FastReader.init();
        OutputWriter outputWriter = new OutputWriter(System.out);

        String line = FastReader.getLine();
        while (line != null) {
            String[] data = line.split(" ");
            Point point1 = new Point(Double.parseDouble(data[0]), Double.parseDouble(data[1]));
            Point point2 = new Point(Double.parseDouble(data[2]), Double.parseDouble(data[3]));
            Point point3 = new Point(Double.parseDouble(data[4]), Double.parseDouble(data[5]));

            double circumference = computeCircumference(point1, point2, point3);
            outputWriter.printLine(String.format("%.2f", circumference));
            line = FastReader.getLine();
        }
        outputWriter.flush();
    }

    private static double computeCircumference(Point point1, Point point2, Point point3) {
        double radius = radius(point1, point2, point3);
        return 2 * Math.PI * radius;
    }

    private static double radius(Point point1, Point point2, Point point3) {
        return radius(distanceBetweenPoints(point1, point2),
                distanceBetweenPoints(point2, point3),
                distanceBetweenPoints(point3, point1));
    }

    private static double radius(double edgeLength1, double edgeLength2, double edgeLength3) {
        double area = triangleArea(edgeLength1, edgeLength2, edgeLength3);
        return (edgeLength1 * edgeLength2 * edgeLength3) / (4 * area);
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

    private static class FastReader {
        private static BufferedReader reader;

        static void init() {
            reader = new BufferedReader(new InputStreamReader(System.in));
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