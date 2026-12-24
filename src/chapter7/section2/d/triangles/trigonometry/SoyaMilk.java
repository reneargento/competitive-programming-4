package chapter7.section2.d.triangles.trigonometry;

import java.io.*;

/**
 * Created by Rene Argento on 22/12/2026.
 */
public class SoyaMilk {

    public static void main(String[] args) throws IOException {
        FastReader.init();
        OutputWriter outputWriter = new OutputWriter(System.out);

        String line = FastReader.getLine();
        while (line != null) {
            String[] data = line.split(" ");
            int length = Integer.parseInt(data[0]);
            int width = Integer.parseInt(data[1]);
            int height = Integer.parseInt(data[2]);
            int angleInDegrees = Integer.parseInt(data[3]);

            double volume = computeVolume(length, width, height, angleInDegrees);
            outputWriter.printLine(String.format("%.3f mL", volume));
            line = FastReader.getLine();
        }
        outputWriter.flush();
    }

    private static double computeVolume(int length, int width, int height, int angleInDegrees) {
        double heightToReachBottomEdge = computeOppositeSideLengthGivenAdjacent(length, angleInDegrees);

        if (heightToReachBottomEdge > height) {
            double triangleBase = height;
            double triangleHeight = computeAdjacentSideLengthGivenOpposite(height, angleInDegrees);
            return (triangleBase * triangleHeight / 2) * width;
        } else {
            double packetVolume = length * height * width;
            double triangleHeight = computeOppositeSideLengthGivenAdjacent(length, angleInDegrees);
            double triangleBase = length;
            double emptyVolume = (triangleBase * triangleHeight / 2) * width;
            return packetVolume - emptyVolume;
        }
    }

    private static double computeAdjacentSideLengthGivenOpposite(double opposideSide, double angleInDegrees) {
        return opposideSide / Math.tan(Math.toRadians(angleInDegrees));
    }

    private static double computeOppositeSideLengthGivenAdjacent(double adjacentSide, double angleInDegrees) {
        return adjacentSide * Math.tan(Math.toRadians(angleInDegrees));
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