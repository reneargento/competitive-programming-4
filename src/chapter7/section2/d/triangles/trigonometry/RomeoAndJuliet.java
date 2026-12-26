package chapter7.section2.d.triangles.trigonometry;

import java.io.*;

/**
 * Created by Rene Argento on 24/12/2026.
 */
public class RomeoAndJuliet {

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
            Point pointA = new Point(Double.parseDouble(data[0]), Double.parseDouble(data[1]));
            Point pointB = new Point(Double.parseDouble(data[2]), Double.parseDouble(data[3]));
            double angleCMD = Double.parseDouble(data[4]);
            double angleEMF = Double.parseDouble(data[5]);

            double maximumDistance = computeMaximumDistance(pointA, pointB, angleCMD, angleEMF);
            outputWriter.printLine(String.format("%.3f", maximumDistance));
            line = FastReader.getLine();
        }
        outputWriter.flush();
    }

    private static double computeMaximumDistance(Point pointA, Point pointB, double angleCMD, double angleEMF) {
        double distanceAB = distanceBetweenPoints(pointA, pointB);
        double lengthAM = computeAdjacentSideLengthGivenOpposite(distanceAB, angleCMD);
        double lengthAN = computeAdjacentSideLengthGivenOpposite(distanceAB, angleEMF);
        return lengthAM + lengthAN;
    }

    private static double distanceBetweenPoints(Point point1, Point point2) {
        return Math.sqrt(Math.pow(point1.x - point2.x, 2) + Math.pow(point1.y - point2.y, 2));
    }

    private static double computeAdjacentSideLengthGivenOpposite(double opposideSide, double angleInDegrees) {
        return opposideSide / Math.tan(Math.toRadians(angleInDegrees));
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