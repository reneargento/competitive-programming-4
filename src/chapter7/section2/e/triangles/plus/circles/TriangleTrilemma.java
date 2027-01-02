package chapter7.section2.e.triangles.plus.circles;

import java.io.*;
import java.util.Arrays;
import java.util.StringTokenizer;

/**
 * Created by Rene Argento on 31/12/2026.
 */
public class TriangleTrilemma {

    private static class Point {
        int x;
        int y;

        public Point(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    public static void main(String[] args) throws IOException {
        FastReader.init();
        OutputWriter outputWriter = new OutputWriter(System.out);
        int tests = FastReader.nextInt();

        for (int t = 1; t <= tests; t++) {
            Point point1 = new Point(FastReader.nextInt(), FastReader.nextInt());
            Point point2 = new Point(FastReader.nextInt(), FastReader.nextInt());
            Point point3 = new Point(FastReader.nextInt(), FastReader.nextInt());

            String classification = classifyTriangle(point1, point2, point3);
            outputWriter.printLine(String.format("Case #%d: %s", t, classification));
        }
        outputWriter.flush();
    }

    private static String classifyTriangle(Point point1, Point point2, Point point3) {
        int edgeLength1 = distanceBetweenPointsSquared(point1, point2);
        int edgeLength2 = distanceBetweenPointsSquared(point2, point3);
        int edgeLength3 = distanceBetweenPointsSquared(point3, point1);
        if (!isValidTriangleInt(point1, point2, point3)) {
            return "not a triangle";
        }

        int[] edgeLengths = { edgeLength1, edgeLength2, edgeLength3 };
        Arrays.sort(edgeLengths);

        String angleClassification;
        String lengthClassification;
        if (edgeLengths[0] + edgeLengths[1] == edgeLengths[2]) {
            angleClassification = "right";
        } else if (edgeLengths[0] + edgeLengths[1] < edgeLengths[2]) {
            angleClassification = "obtuse";
        } else {
            angleClassification = "acute";
        }

        if (edgeLength1 == edgeLength2
                || edgeLength1 == edgeLength3
                || edgeLength2 == edgeLength3) {
            lengthClassification = "isosceles";
        } else {
            lengthClassification = "scalene";
        }
        return lengthClassification + " " + angleClassification + " triangle";
    }

    private static int distanceBetweenPointsSquared(Point point1, Point point2) {
        return (int) (Math.pow(point1.x - point2.x, 2) + Math.pow(point1.y - point2.y, 2));
    }

    private static boolean isValidTriangleInt(Point point1, Point point2, Point point3) {
        long crossProduct = (point2.x - point1.x) * (point3.y - point1.y)
                - (point2.y - point1.y) * (point3.x - point1.x);
        return crossProduct != 0;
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