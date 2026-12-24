package chapter7.section2.d.triangles.trigonometry;

import java.io.*;
import java.util.Arrays;
import java.util.StringTokenizer;

/**
 * Created by Rene Argento on 23/12/2026.
 */
public class AllDifferentDirections {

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

        int directions = FastReader.nextInt();
        while (directions != 0) {
            Point[] destinations = new Point[directions];
            for (int i = 0; i < destinations.length; i++) {
                String[] instructions = FastReader.getLine().split(" ");
                destinations[i] = computeDestination(instructions);
            }
            Point averageDestination = computeAverageDestination(destinations);
            double maximumDistance = computeMaximumDistance(destinations, averageDestination);
            outputWriter.printLine(averageDestination.x + " " + averageDestination.y + " " + maximumDistance);
            directions = FastReader.nextInt();
        }
        outputWriter.flush();
    }

    private static Point computeDestination(String[] instructions) {
        Point location = new Point(Double.parseDouble(instructions[0]), Double.parseDouble(instructions[1]));
        double angle = 0;

        for (int i = 2; i < instructions.length; i += 2) {
            String type = instructions[i];
            double value = Double.parseDouble(instructions[i + 1]);

            if (type.equals("start")) {
                angle = value;
            } else if (type.equals("turn")) {
                angle += value;
            } else {
                double xDelta = computeAdjacentSideLengthGivenHypotenuse(value, angle);
                double yDelta = computeOppositeSideLengthGivenHypotenuse(value, angle);
                location.x += xDelta;
                location.y += yDelta;
            }
        }
        return location;
    }

    private static double computeAdjacentSideLengthGivenHypotenuse(double hypotenuse, double angleInDegrees) {
        return hypotenuse * Math.cos(Math.toRadians(angleInDegrees));
    }

    private static double computeOppositeSideLengthGivenHypotenuse(double hypotenuse, double angleInDegrees) {
        return hypotenuse * Math.sin(Math.toRadians(angleInDegrees));
    }

    private static Point computeAverageDestination(Point[] destinations) {
        double totalX = 0;
        double totalY = 0;
        int destinationsNumber = destinations.length;

        for (Point point : destinations) {
            totalX += point.x;
            totalY += point.y;
        }
        return new Point(totalX / destinationsNumber, totalY / destinationsNumber);
    }

    private static double computeMaximumDistance(Point[] destinations, Point averageDestination) {
        double[] distances = new double[destinations.length];
        for (int i = 0; i < destinations.length; i++) {
            distances[i] = distanceBetweenPoints(destinations[i], averageDestination);
        }
        Arrays.sort(distances);
        return distances[distances.length - 1];
    }

    private static double distanceBetweenPoints(Point point1, Point point2) {
        return Math.sqrt(Math.pow(point1.x - point2.x, 2) + Math.pow(point1.y - point2.y, 2));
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