package chapter7.section2.c.circles.only;

import java.io.*;

/**
 * Created by Rene Argento on 11/12/2026.
 */
public class TheKissingCircles {

    private static class Result {
        double smallCircleRadius;
        double surroundedArea;
        double outsideArea;

        public Result(double smallCircleRadius, double surroundedArea, double outsideArea) {
            this.smallCircleRadius = smallCircleRadius;
            this.surroundedArea = surroundedArea;
            this.outsideArea = outsideArea;
        }
    }

    public static void main(String[] args) throws IOException {
        FastReader.init();
        OutputWriter outputWriter = new OutputWriter(System.out);

        String line = FastReader.getLine();
        while (line != null) {
            String[] data = line.split(" ");
            int radius = Integer.parseInt(data[0]);
            int smallCircles = Integer.parseInt(data[1]);

            Result result = checkCircles(radius, smallCircles);
            outputWriter.printLine(String.format("%.10f %.10f %.10f", result.smallCircleRadius,
                    result.surroundedArea, result.outsideArea));
            line = FastReader.getLine();
        }
        outputWriter.flush();
    }

    private static Result checkCircles(int radius, int smallCircles) {
        if (radius == 0 || smallCircles == 1) {
            return new Result(radius, 0, 0);
        }

        double centralAngle = 180 / (double) smallCircles;
        double centralAngleRadians = Math.toRadians(centralAngle);
        double smallCircleRadius = (radius * Math.sin(centralAngleRadians))
                / (1 + Math.sin(centralAngleRadians));

        double centralTriangleLength1 = radius - smallCircleRadius;
        double centralTriangleLength2 = smallCircleRadius * 2;
        double triangleArea = triangleArea(centralTriangleLength1, centralTriangleLength1, centralTriangleLength2);
        double smallCircleAngle = angleInRadiansGivenSideLengths(centralTriangleLength1, centralTriangleLength2,
                centralTriangleLength1);
        double smallCircleSectorArea = sectorAreaGivenAngleRadians(smallCircleAngle, smallCircleRadius);
        double surroundedArea = (triangleArea - (smallCircleSectorArea * 2)) * smallCircles;

        double circleArea = getCircleArea(radius);
        double smallCircleArea = getCircleArea(smallCircleRadius);
        double outsideArea = circleArea - (smallCircleArea * smallCircles) - surroundedArea;

        return new Result(smallCircleRadius, surroundedArea, outsideArea);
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

    private static double getCircleArea(double radius) {
        return Math.PI * radius * radius;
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