package chapter7.section2.b.lines;

import java.io.*;

/**
 * Created by Rene Argento on 02/12/2026.
 */
public class TheOtherTwoTrees {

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
            String[] data = line.split("\\s+");
            double point1x = Double.parseDouble(data[0]);
            double point1y = Double.parseDouble(data[1]);
            double point2x = Double.parseDouble(data[2]);
            double point2y = Double.parseDouble(data[3]);

            String result = computeOtherTrees(new Point(point1x, point1y), new Point(point2x, point2y));
            outputWriter.printLine(result);
            line = FastReader.getLine();
        }
        outputWriter.flush();
    }

    private static String computeOtherTrees(Point point1, Point point2) {
        double centerX = (point1.x + point2.x) / 2;
        double centerY = (point1.y + point2.y) / 2;
        Point center = new Point(centerX, centerY);

        Point rotatedPoint1 = rotatePoint(point1, 90, center);
        Point rotatedPoint2 = rotatePoint(point2, 90, center);
        return String.format("%.10f %.10f %.10f %.10f", rotatedPoint1.x, rotatedPoint1.y, rotatedPoint2.x, rotatedPoint2.y);
    }

    private static Point rotatePoint(Point point, double degrees, Point center) {
        double radians = degreesToRadians(degrees);
        double deltaX = point.x - center.x;
        double deltaY = point.y - center.y;

        double rotatedX = deltaX * Math.cos(radians) - deltaY * Math.sin(radians);
        double rotatedY = deltaX * Math.sin(radians) + deltaY * Math.cos(radians);
        return new Point(rotatedX + center.x, rotatedY + center.y);
    }

    private static double degreesToRadians(double degrees) {
        return degrees * Math.PI / 180.0;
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