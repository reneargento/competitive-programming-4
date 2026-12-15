package chapter7.section2.c.circles.only;

import java.io.*;

/**
 * Created by Rene Argento on 13/12/2026.
 */
public class PolygonInsideACircle {

    public static void main(String[] args) throws IOException {
        FastReader.init();
        OutputWriter outputWriter = new OutputWriter(System.out);

        String line = FastReader.getLine();
        while (line != null) {
            String[] data = line.split(" ");
            double radius = Double.parseDouble(data[0]);
            double numberOfSides = Double.parseDouble(data[1]);

            double polygonArea = computePolygonArea(radius, numberOfSides);
            outputWriter.printLine(String.format("%.3f", polygonArea));
            line = FastReader.getLine();
        }
        outputWriter.flush();
    }

    private static double computePolygonArea(double radius, double numberOfSides) {
        double halfAngle = 360 / numberOfSides / 2;
        double height = computeAdjacentSideLengthGivenHypotenuse(radius, halfAngle);
        double base = computeOppositeSideLengthGivenHypotenuse(radius, halfAngle);
        double triangleArea = (base * height) / 2.0;
        return triangleArea * (numberOfSides * 2);
    }

    private static double computeAdjacentSideLengthGivenHypotenuse(double hypotenuse, double angleInDegrees) {
        return hypotenuse * Math.cos(Math.toRadians(angleInDegrees));
    }

    private static double computeOppositeSideLengthGivenHypotenuse(double hypotenuse, double angleInDegrees) {
        return hypotenuse * Math.sin(Math.toRadians(angleInDegrees));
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