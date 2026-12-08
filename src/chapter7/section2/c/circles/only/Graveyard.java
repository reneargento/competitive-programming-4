package chapter7.section2.c.circles.only;

import java.io.*;

/**
 * Created by Rene Argento on 06/12/2026.
 */
public class Graveyard {

    public static void main(String[] args) throws IOException {
        FastReader.init();
        OutputWriter outputWriter = new OutputWriter(System.out);

        String line = FastReader.getLine();
        while (line != null) {
            String[] data = line.split(" ");
            int currentStatues = Integer.parseInt(data[0]);
            int statuesToAdd = Integer.parseInt(data[1]);

            double minimalTravelDistance = computeMinimalTravelDistance(currentStatues, statuesToAdd);
            outputWriter.printLine(minimalTravelDistance);
            line = FastReader.getLine();
        }
        outputWriter.flush();
    }

    private static double computeMinimalTravelDistance(int currentStatues, int statuesToAdd) {
        double minimalTravelDistance = 0;
        int totalStatues = currentStatues + statuesToAdd;
        double currentDistancePerStatue = 10000.0 / currentStatues;
        double neededDistancePerStatue = 10000.0 / totalStatues;

        for (int statue = 1; statue <= currentStatues; statue++) {
            double currentPosition = statue * currentDistancePerStatue;
            double correctIndex = Math.round(currentPosition / neededDistancePerStatue);

            double distanceToMove = Math.abs(currentPosition - correctIndex * neededDistancePerStatue);
            minimalTravelDistance += distanceToMove;
        }
        return minimalTravelDistance;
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