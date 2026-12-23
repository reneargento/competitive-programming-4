package chapter7.section2.d.triangles.trigonometry;

import java.io.*;

/**
 * Created by Rene Argento on 21/12/2026.
 */
public class FlatLandPianoMovers {

    private static class SidePair {
        int side1;
        int side2;

        public SidePair(int side1, int side2) {
            this.side1 = side1;
            this.side2 = side2;
        }
    }

    private static final double EPSILON = .000000001;

    public static void main(String[] args) throws IOException {
        FastReader.init();
        OutputWriter outputWriter = new OutputWriter(System.out);

        String line = FastReader.getLine();
        while (line != null) {
            String[] data = line.split("\\s+");
            SidePair piano = convertPair(data[0]);

            for (int i = 1; i < data.length; i++) {
                SidePair corner = convertPair(data[i]);
                char result = fitsInCorner(piano, corner);
                outputWriter.print(result);
            }
            outputWriter.printLine();
            line = FastReader.getLine();
        }
        outputWriter.flush();
    }

    private static SidePair convertPair(String pair) {
        String[] lengths = pair.split(",");
        return new SidePair(Integer.parseInt(lengths[0]), Integer.parseInt(lengths[1]));
    }

    private static char fitsInCorner(SidePair piano, SidePair corner) {
        int shortestSide = Math.min(piano.side1, piano.side2);
        if (corner.side1 < shortestSide || corner.side2 < shortestSide) {
            return 'N';
        }
        int longestSide = Math.max(piano.side1, piano.side2);
        double low = 0;
        double high = Math.PI / 2;
        double heightToClearCorner1 = 0;

        while (Math.abs(high - low) > EPSILON) {
            double middle1 = (low + high) / 2;
            double middle2 = (middle1 + high) / 2;
            heightToClearCorner1 = computeHeightNeeded(middle1, shortestSide, longestSide, corner.side1);
            double heightToClearCorner2 = computeHeightNeeded(middle2, shortestSide, longestSide, corner.side1);

            if (heightToClearCorner1 < heightToClearCorner2) {
                low = middle1;
            } else {
                high = middle1;
            }
        }
        return heightToClearCorner1 <= corner.side2 ? 'Y' : 'N';
    }

    private static double computeHeightNeeded(double angle, double shortestSide, double longestSide, double corridorWidth) {
        double rightmostPoint = longestSide * Math.cos(angle) +
                shortestSide * Math.sin(angle) - corridorWidth;
        return rightmostPoint * Math.tan(angle)
                + shortestSide * Math.cos(angle);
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