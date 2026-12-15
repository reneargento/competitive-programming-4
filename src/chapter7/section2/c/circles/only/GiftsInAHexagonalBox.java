package chapter7.section2.c.circles.only;

import java.io.*;

/**
 * Created by Rene Argento on 13/12/2026.
 */
public class GiftsInAHexagonalBox {

    public static void main(String[] args) throws IOException {
        FastReader.init();
        OutputWriter outputWriter = new OutputWriter(System.out);

        String line = FastReader.getLine();
        while (line != null) {
            double hexagonSideLength = Double.parseDouble(line);
            double[] radius = computeRadius(hexagonSideLength);

            for (int i = 0; i < radius.length; i++) {
                if (i > 0) {
                    outputWriter.print(" ");
                }
                outputWriter.print(String.format("%.10f", radius[i]));
            }
            outputWriter.printLine();
            line = FastReader.getLine();
        }
        outputWriter.flush();
    }

    private static double[] computeRadius(double hexagonSideLength) {
        double[] radius = new double[4];
        double halfAngle = 360.0 / 6 / 2;

        radius[0] = computeAdjacentSideLengthGivenOpposite(hexagonSideLength / 2, halfAngle);
        radius[1] = (2 * Math.sqrt(3.0) - 3) * hexagonSideLength;
        radius[2] = computeAdjacentSideLengthGivenHypotenuse(hexagonSideLength / 2, halfAngle);
        radius[3] = (0.6 * Math.sqrt(7.0) - 0.7 * Math.sqrt(3.0)) * hexagonSideLength;
        return radius;
    }

    private static double computeAdjacentSideLengthGivenOpposite(double opposideSide, double angleInDegrees) {
        return opposideSide / Math.tan(Math.toRadians(angleInDegrees));
    }

    private static double computeAdjacentSideLengthGivenHypotenuse(double hypotenuse, double angleInDegrees) {
        return hypotenuse * Math.cos(Math.toRadians(angleInDegrees));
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