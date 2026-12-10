package chapter7.section2.c.circles.only;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

/**
 * Created by Rene Argento on 09/12/2026.
 */
public class ChocolateChipCookies {

    private static class Point {
        double x;
        double y;

        public Point(double x, double y) {
            this.x = x;
            this.y = y;
        }
    }

    private static final double EPSILON = 1E-9;

    public static void main(String[] args) throws IOException {
        FastReader.init();
        OutputWriter outputWriter = new OutputWriter(System.out);
        int tests = FastReader.nextInt();
        FastReader.getLine();

        for (int t = 0; t < tests; t++) {
            if (t > 0) {
                outputWriter.printLine();
            }
            List<Point> chips = new ArrayList<>();
            String line = FastReader.getLine();

            while (line != null && !line.isEmpty()) {
                String[] data = line.split(" ");
                double x = Double.parseDouble(data[0]);
                double y = Double.parseDouble(data[1]);
                chips.add(new Point(x, y));
                line = FastReader.getLine();
            }
            int maximumChips = computeMaximumChips(chips);
            outputWriter.printLine(maximumChips);
        }
        outputWriter.flush();
    }

    private static int computeMaximumChips(List<Point> chips) {
        if (chips.isEmpty()) {
            return 0;
        }
        int maximumChips = 1;

        for (Point chip : chips) {
            for (Point otherChip : chips) {
                Point[] centers = circleCenterFrom2PointsAndRadius(chip, otherChip, 2.5);
                if (centers == null) {
                    continue;
                }
                int chipsCountCenter1 = countMaxChipsWithCenter(chips, centers[0]);
                int chipsCountCenter2 = countMaxChipsWithCenter(chips, centers[1]);
                int maximumChipsCandidate = Math.max(chipsCountCenter1, chipsCountCenter2);
                maximumChips = Math.max(maximumChips, maximumChipsCandidate);
            }
        }
        return maximumChips;
    }

    private static int countMaxChipsWithCenter(List<Point> chips, Point center) {
        int chipsCount = 0;
        for (Point chip : chips) {
            if (isPointInsideCircle(chip, center, 2.5) < 2) {
                chipsCount++;
            }
        }
        return chipsCount;
    }

    private static Point[] circleCenterFrom2PointsAndRadius(Point point1, Point point2, double radius) {
        double distanceBetweenPoints = Math.sqrt(Math.pow(point1.x - point2.x, 2) + Math.pow(point1.y - point2.y, 2));

        if (distanceBetweenPoints == 0 || distanceBetweenPoints > 2 * radius) {
            return null;
        }
        // Point halfway between the two points
        double point3X = (point1.x + point2.x) / 2;
        double point3Y = (point1.y + point2.y) / 2;

        double baseX = Math.sqrt(Math.pow(radius, 2) - Math.pow(distanceBetweenPoints / 2, 2))
                * (point1.y - point2.y) / distanceBetweenPoints;
        double baseY = Math.sqrt(Math.pow(radius, 2) - Math.pow(distanceBetweenPoints / 2, 2))
                * (point2.x - point1.x) / distanceBetweenPoints;

        double center1X = point3X + baseX;
        double center1Y = point3Y + baseY;
        Point center1 = new Point(center1X, center1Y);

        double center2X = point3X - baseX;
        double center2Y = point3Y - baseY;
        Point center2 = new Point(center2X, center2Y);
        return new Point[]{ center1, center2 };
    }

    private static int isPointInsideCircle(Point point, Point center, double radius) {
        double xDistance = point.x - center.x;
        double yDistance = point.y - center.y;
        double distanceSquared = xDistance * xDistance + yDistance * yDistance;
        double radiusSquared = radius * radius;

        if (distanceSquared < radiusSquared - EPSILON) {
            return 0; // Inside
        }
        if (Math.abs(distanceSquared - radiusSquared) < EPSILON) {
            return 1; // On the border / circumference
        }
        return 2; // Outside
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