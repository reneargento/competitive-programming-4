package chapter7.section2.b.lines;

import java.io.*;
import java.util.StringTokenizer;

/**
 * Created by Rene Argento on 29/11/2026.
 */
public class Logo2 {

    private static class Command {
        String type;
        String value;

        public Command(String type, String value) {
            this.type = type;
            this.value = value;
        }
    }

    private static class Point {
        public double x;
        public double y;

        public Point(double x, double y) {
            this.x = x;
            this.y = y;
        }
    }

    private static final double EPSILON = 1E-2;

    public static void main(String[] args) throws IOException {
        FastReader.init();
        OutputWriter outputWriter = new OutputWriter(System.out);
        int tests = FastReader.nextInt();

        for (int t = 0; t < tests; t++) {
            Command[] commands = new Command[FastReader.nextInt()];
            for (int i = 0; i < commands.length; i++) {
                commands[i] = new Command(FastReader.next(), FastReader.next());
            }

            Point currentLocation = new Point(0, 0);
            double angle = 0;
            int missingNumber = computeMissingNumber(commands, currentLocation, angle, 0, 0,
                    false);
            outputWriter.printLine(missingNumber);
        }
        outputWriter.flush();
    }

    private static int computeMissingNumber(Command[] commands, Point currentLocation, double angle, int commandIndex,
                                            int missingNumber, boolean isAngleCandidate) {
        for (int i = commandIndex; i < commands.length; i++) {
            if (commands[i].type.equals("fd") || commands[i].type.equals("bk")) {
                if (commands[i].value.equals("?")) {
                    return computeMissingNumber(commands, currentLocation, angle, i + 1, missingNumber,
                            false);
                } else {
                    int length = Integer.parseInt(commands[i].value);
                    if (commands[i].type.equals("bk")) {
                        length = -length;
                    }
                    Point deltaPoint = computeCartesianCoordinates(length, angle);
                    currentLocation = new Point(currentLocation.x + deltaPoint.x, currentLocation.y + deltaPoint.y);
                }
            } else {
                if (commands[i].value.equals("?")) {
                    for (int angleCandidate = 0; angleCandidate <= 359; angleCandidate++) {
                        double deltaAngle = angleCandidate;
                        if (commands[i].type.equals("rt")) {
                            deltaAngle = -deltaAngle;
                        }
                        int result = computeMissingNumber(commands, currentLocation, angle + deltaAngle,
                                i + 1, angleCandidate, true);
                        if (result == angleCandidate) {
                            return angleCandidate;
                        }
                    }
                } else {
                    int deltaAngle = Integer.parseInt(commands[i].value);
                    if (commands[i].type.equals("lt")) {
                        angle += deltaAngle;
                    } else {
                        angle -= deltaAngle;
                    }
                }
            }
        }

        if (isAngleCandidate) {
            if (Math.abs(currentLocation.x) < EPSILON
                    && Math.abs(currentLocation.y) < EPSILON) {
                return missingNumber;
            } else {
                return -1;
            }
        } else {
            return (int) Math.round(distanceBetweenPoints(currentLocation, new Point(0, 0)) + EPSILON);
        }
    }

    private static Point computeCartesianCoordinates(double radius, double angle) {
        double x = radius * Math.cos(Math.toRadians(angle));
        double y = radius * Math.sin(Math.toRadians(angle));
        return new Point(x, y);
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