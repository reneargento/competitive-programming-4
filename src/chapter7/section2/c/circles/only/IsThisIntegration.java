package chapter7.section2.c.circles.only;

import java.io.*;

/**
 * Created by Rene Argento on 10/12/2026.
 */
// Based on https://lbv-pc.blogspot.com/2012/11/is-this-integration.html
public class IsThisIntegration {

    private static class Result {
        double area1;
        double area2;
        double area3;

        public Result(double area1, double area2, double area3) {
            this.area1 = area1;
            this.area2 = area2;
            this.area3 = area3;
        }
    }

    public static void main(String[] args) throws IOException {
        FastReader.init();
        OutputWriter outputWriter = new OutputWriter(System.out);

        String line = FastReader.getLine();
        while (line != null) {
            double radius = Double.parseDouble(line);
            Result result = computeAreas(radius);
            outputWriter.printLine(String.format("%.3f %.3f %.3f", result.area1, result.area2, result.area3));
            line = FastReader.getLine();
        }
        outputWriter.flush();
    }

    private static Result computeAreas(double radius) {
        if (radius == 0) {
            return new Result(0, 0, 0);
        }
        double halfRadius = radius / 2.0;
        double heightOfIntersection = Math.sqrt(radius * radius - halfRadius * halfRadius);
        double sectorAngle = angleGivenSideLengths(radius, heightOfIntersection, halfRadius);
        double sectorArea = sectorAreaGivenAngleRadians(sectorAngle, radius);
        double triangleArea = triangleArea(radius, heightOfIntersection, halfRadius);
        double segmentArea = sectorArea - triangleArea;
        double topRectangleArea = radius * (radius - heightOfIntersection);
        double area3 = topRectangleArea - 2 * segmentArea;

        double squareArea = radius * radius;
        double quarterCircleArea = getCircleArea(radius) / 4.0;
        double squareAreaMinusQuarterCircle = squareArea - quarterCircleArea;
        double area2 = squareAreaMinusQuarterCircle - (2 * area3);

        double area1 = squareArea - (4 * area2) - (4 * area3);
        return new Result(area1, 4 * area2, 4 * area3);
    }

    private static double angleGivenSideLengths(double sideLength1, double sideLength2, double sideLength3) {
        double squaredLengths = (sideLength1 * sideLength1) + (sideLength2 * sideLength2) - (sideLength3 * sideLength3);
        return Math.acos(squaredLengths / (2 * sideLength1 * sideLength2));
    }

    private static double getCircleArea(double radius) {
        return Math.PI * radius * radius;
    }

    private static double sectorAreaGivenAngleRadians(double angle, double radius) {
        return radius * radius * angle / 2.0;
    }

    private static double triangleArea(double edgeLength1, double edgeLength2, double edgeLength3) {
        double semiPerimeter = (edgeLength1 + edgeLength2 + edgeLength3) / 2;
        return Math.sqrt(semiPerimeter * (semiPerimeter - edgeLength1)
                * (semiPerimeter - edgeLength2)
                * (semiPerimeter - edgeLength3));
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