package chapter7.section2.b.lines;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

/**
 * Created by Rene Argento on 29/11/2026.
 */
public class HurricaneDanger {

    private static class Point {
        public double x;
        public double y;

        public Point(double x, double y) {
            this.x = x;
            this.y = y;
        }
    }

    private static class Vector {
        public double x;
        public double y;

        public Vector(double x, double y) {
            this.x = x;
            this.y = y;
        }

        public Vector(Point point1, Point point2) {
            x = point2.x - point1.x;
            y = point2.y - point1.y;
        }
    }

    private static class City {
        String name;
        Point coordinates;

        public City(String name, Point coordinates) {
            this.name = name;
            this.coordinates = coordinates;
        }
    }

    private static final double EPSILON = 1E-9;

    public static void main(String[] args) throws IOException {
        FastReader.init();
        OutputWriter outputWriter = new OutputWriter(System.out);
        int tests = FastReader.nextInt();

        for (int t = 0; t < tests; t++) {
            Point linePoint1 = new Point(FastReader.nextInt(), FastReader.nextInt());
            Point linePoint2 = new Point(FastReader.nextInt(), FastReader.nextInt());
            City[] cities = new City[FastReader.nextInt()];
            for (int i = 0; i < cities.length; i++) {
                cities[i] = new City(FastReader.next(), new Point(FastReader.nextInt(), FastReader.nextInt()));
            }

            List<String> mostDangerousCities = computeMostDangerousCities(cities, linePoint1, linePoint2);
            outputWriter.print(mostDangerousCities.get(0));
            for (int i = 1; i < mostDangerousCities.size(); i++) {
                outputWriter.print(" " + mostDangerousCities.get(i));
            }
            outputWriter.printLine();
        }
        outputWriter.flush();
    }

    private static List<String> computeMostDangerousCities(City[] cities, Point linePoint1, Point linePoint2) {
        List<String> mostDangerousCities = new ArrayList<>();
        double smallestDistance = Double.POSITIVE_INFINITY;

        for (City city : cities) {
            double distanceCandidate = distanceFromPointToLine(city.coordinates, linePoint1, linePoint2);
            if (Math.abs(smallestDistance - distanceCandidate) < EPSILON) {
                mostDangerousCities.add(city.name);
            } else if (smallestDistance - distanceCandidate > EPSILON) {
                mostDangerousCities = new ArrayList<>();
                mostDangerousCities.add(city.name);
                smallestDistance = distanceCandidate;
            }
        }
        return mostDangerousCities;
    }

    private static double distanceFromPointToLine(Point point, Point linePoint1, Point linePoint2) {
        // Formula: c = a + u * ab
        Vector point1ToPointVector = new Vector(linePoint1, point);
        Vector point1ToPoint2Vector = new Vector(linePoint1, linePoint2);

        double valueToScale = dotProduct(point1ToPointVector, point1ToPoint2Vector)
                / normalizedSquare(point1ToPoint2Vector);
        Vector scaledVector = scale(point1ToPoint2Vector, valueToScale);

        Point closestPointInLine = translatePoint(linePoint1, scaledVector);
        return distanceBetweenPoints(point, closestPointInLine);
    }

    private static double dotProduct(Vector vector1, Vector vector2) {
        return vector1.x * vector2.x + vector1.y * vector2.y;
    }

    private static double normalizedSquare(Vector vector) {
        return vector.x * vector.x + vector.y * vector.y;
    }

    private static Vector scale(Vector vector, double size) {
        return new Vector(vector.x * size, vector.y * size);
    }

    private static Point translatePoint(Point point, Vector vector) {
        return new Point(point.x + vector.x, point.y + vector.y);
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