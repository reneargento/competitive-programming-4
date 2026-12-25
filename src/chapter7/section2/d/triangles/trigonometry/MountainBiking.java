package chapter7.section2.d.triangles.trigonometry;

import java.io.*;
import java.util.StringTokenizer;

/**
 * Created by Rene Argento on 23/12/2026.
 */
public class MountainBiking {

    private static class MountainSegment {
        int distance;
        int angleInDegrees;

        public MountainSegment(int distance, int angleInDegrees) {
            this.distance = distance;
            this.angleInDegrees = angleInDegrees;
        }
    }

    public static void main(String[] args) throws IOException {
        FastReader.init();
        OutputWriter outputWriter = new OutputWriter(System.out);

        MountainSegment[] mountainSegments = new MountainSegment[FastReader.nextInt()];
        double gravity = FastReader.nextDouble();
        for (int i = 0; i < mountainSegments.length; i++) {
            int distance = FastReader.nextInt();
            int angleInDegrees = FastReader.nextInt();
            mountainSegments[i] = new MountainSegment(distance, angleInDegrees);
        }

        for (int i = 0; i < mountainSegments.length; i++) {
            double velocity = computeVelocity(mountainSegments, gravity, i);
            outputWriter.printLine(velocity);
        }
        outputWriter.flush();
    }

    private static double computeVelocity(MountainSegment[] mountainSegment, double gravity, int startSegmentIndex) {
        double velocity = 0;
        for (int i = startSegmentIndex; i < mountainSegment.length; i++) {
            double acceleration = gravity * Math.cos(Math.toRadians(mountainSegment[i].angleInDegrees));
            velocity = Math.sqrt(velocity * velocity + 2 * acceleration * mountainSegment[i].distance);
        }
        return velocity;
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