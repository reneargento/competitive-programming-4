package chapter7.section2.c.circles.only;

import java.io.*;

/**
 * Created by Rene Argento on 11/12/2026.
 */
public class Satellites {

    public static void main(String[] args) throws IOException {
        FastReader.init();
        OutputWriter outputWriter = new OutputWriter(System.out);

        String line = FastReader.getLine();
        while (line != null) {
            String[] data = line.split(" ");
            int surfaceDistance = Integer.parseInt(data[0]);
            int angle = Integer.parseInt(data[1]);

            double[] distances = computeDistances(surfaceDistance, angle, data[2]);
            outputWriter.printLine(String.format("%.6f %.6f", distances[0], distances[1]));
            line = FastReader.getLine();
        }
        outputWriter.flush();
    }

    private static double[] computeDistances(int surfaceDistance, double angle, String type) {
        double totalRadius = 6440 + surfaceDistance;
        if (type.equals("min")) {
            angle /= 60;
        }

        angle %= 360;
        if (angle > 180) {
            angle = 360 - angle;
        }
        double arcDistance = arcLength(angle, totalRadius);
        double chordDistance = chordLength(angle, totalRadius);
        return new double[] { arcDistance, chordDistance };
    }

    private static double chordLength(double angle, double radius) {
        return 2 * radius * Math.sin(Math.toRadians(angle / 2));
    }

    private static double arcLength(double angle, double radius) {
        return 2 * Math.PI * radius * angle / 360.0;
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