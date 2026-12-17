package chapter7.section2.c.circles.only;

import java.io.*;

/**
 * Created by Rene Argento on 15/12/2026.
 */
public class HalfACookie {

    private static class Result {
        double area1;
        double area2;

        public Result(double area1, double area2) {
            this.area1 = area1;
            this.area2 = area2;
        }
    }

    public static void main(String[] args) throws IOException {
        FastReader.init();
        OutputWriter outputWriter = new OutputWriter(System.out);

        String line = FastReader.getLine();
        while (line != null) {
            String[] data = line.split(" ");
            double radius = Double.parseDouble(data[0]);
            double x = Double.parseDouble(data[1]);
            double y = Double.parseDouble(data[2]);

            Result result = computeAreas(radius, x, y);
            if (result == null) {
                outputWriter.printLine("miss");
            } else {
                outputWriter.printLine(result.area1 + " " + result.area2);
            }
            line = FastReader.getLine();
        }
        outputWriter.flush();
    }

    private static Result computeAreas(double radius, double x, double y) {
        double pointsDistance = Math.sqrt(x * x + y * y);
        if (pointsDistance > radius) {
            return null;
        }
        double chordLength = 2 * Math.sqrt(radius * radius - pointsDistance * pointsDistance);
        double angle = angleInRadiansGivenSideLengths(radius, radius, chordLength);

        double sectorArea = sectorAreaGivenAngleRadians(angle, radius);
        double triangleArea = triangleArea(radius, radius, chordLength);
        double area1 = sectorArea - triangleArea;

        double circleArea = Math.PI * radius * radius;
        double area2 = circleArea - area1;
        double minArea = Math.min(area1, area2);
        double maxArea = Math.max(area1, area2);
        return new Result(maxArea, minArea);
    }

    private static double angleInRadiansGivenSideLengths(double sideLength1, double sideLength2, double sideLength3) {
        double squaredLengths = (sideLength1 * sideLength1) + (sideLength2 * sideLength2) - (sideLength3 * sideLength3);
        return Math.acos(squaredLengths / (2 * sideLength1 * sideLength2));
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