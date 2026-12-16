package chapter7.section2.c.circles.only;

import java.io.*;
import java.util.StringTokenizer;

/**
 * Created by Rene Argento on 15/12/2026.
 */
public class WifiAccess {

    private static class Point {
        double x;
        double y;

        public Point(double x, double y) {
            this.x = x;
            this.y = y;
        }
    }

    private static class Router {
        Point point;
        double radius;

        public Router(Point point, double radius) {
            this.point = point;
            this.radius = radius;
        }
    }

    private static final double EPSILON = 1E-9;

    public static void main(String[] args) throws IOException {
        FastReader.init();
        OutputWriter outputWriter = new OutputWriter(System.out);
        int tests = FastReader.nextInt();

        for (int t = 1; t <= tests; t++) {
            outputWriter.printLine(String.format("Case %d:", t));
            Router[] routers = new Router[FastReader.nextInt()];
            int locations = FastReader.nextInt();

            for (int i = 0; i < routers.length; i++) {
                routers[i] = new Router(new Point(FastReader.nextInt(), FastReader.nextInt()), FastReader.nextInt());
            }
            for (int i = 0; i < locations; i++) {
                Point location = new Point(FastReader.nextInt(), FastReader.nextInt());
                String result = hasWifiCoverage(routers, location);
                outputWriter.printLine(result);
            }
        }
        outputWriter.flush();
    }

    private static String hasWifiCoverage(Router[] routers, Point location) {
        for (Router router : routers) {
            if (isPointInsideCircle(location, router.point, router.radius) <= 1) {
                return "Yes";
            }
        }
        return "No";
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