package chapter7.section2.d.triangles.trigonometry;

import java.io.*;
import java.util.StringTokenizer;

/**
 * Created by Rene Argento on 27/12/2026.
 */
public class Vacuumba {

    private static class Location {
        double x;
        double y;
        double angle;

        public Location(double x, double y, double angle) {
            this.x = x;
            this.y = y;
            this.angle = angle;
        }
    }

    public static void main(String[] args) throws IOException {
        FastReader.init();
        OutputWriter outputWriter = new OutputWriter(System.out);
        int tests = FastReader.nextInt();

        for (int t = 0; t < tests; t++) {
            int segments = FastReader.nextInt();
            Location location = new Location(0, 0, 0);

            for (int i = 0; i < segments; i++) {
                double rotationDegrees = FastReader.nextDouble();
                double distance = FastReader.nextDouble();
                location = computeNextLocation(location, rotationDegrees, distance);
            }
            outputWriter.printLine(location.x + " " + location.y);
        }
        outputWriter.flush();
    }

    private static Location computeNextLocation(Location location, double rotationDegrees, double distance) {
        double nextAngleInDegrees = location.angle - rotationDegrees;
        double nextX = location.x +
                computeOppositeSideLengthGivenHypotenuse(distance, nextAngleInDegrees);
        double nextY = location.y +
                computeAdjacentSideLengthGivenHypotenuse(distance, nextAngleInDegrees);
        return new Location(nextX, nextY, nextAngleInDegrees);
    }

    private static double computeAdjacentSideLengthGivenHypotenuse(double hypotenuse, double angleInDegrees) {
        return hypotenuse * Math.cos(Math.toRadians(angleInDegrees));
    }

    private static double computeOppositeSideLengthGivenHypotenuse(double hypotenuse, double angleInDegrees) {
        return hypotenuse * Math.sin(Math.toRadians(angleInDegrees));
    }

    private static class FastReader {
        private static BufferedReader reader;
        private static StringTokenizer tokenizer;

        static void init() {
            reader = new BufferedReader(new InputStreamReader(System.in));
            tokenizer = new StringTokenizer("");
        }

        private static String next() throws IOException {
            while (!tokenizer.hasMoreTokens()) {
                tokenizer = new StringTokenizer(reader.readLine());
            }
            return tokenizer.nextToken();
        }

        private static int nextInt() throws IOException {
            return Integer.parseInt(next());
        }

        private static double nextDouble() throws IOException {
            return Double.parseDouble(next());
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