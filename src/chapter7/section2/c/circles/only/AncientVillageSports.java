package chapter7.section2.c.circles.only;

import java.io.*;
import java.util.StringTokenizer;

/**
 * Created by Rene Argento on 13/12/2026.
 */
public class AncientVillageSports {

    private static class Result {
        double spectatorsArea;
        double officialsArea;

        public Result(double spectatorsArea, double officialsArea) {
            this.spectatorsArea = spectatorsArea;
            this.officialsArea = officialsArea;
        }
    }

    public static void main(String[] args) throws IOException {
        FastReader.init();
        OutputWriter outputWriter = new OutputWriter(System.out);

        int caseId = 1;
        int sides = FastReader.nextInt();

        while (sides >= 3) {
            double polygonArea = FastReader.nextDouble();
            Result result = computeAreas(sides, polygonArea);
            outputWriter.printLine(String.format("Case %d: %.5f %.5f", caseId, result.spectatorsArea,
                    result.officialsArea));

            caseId++;
            sides = FastReader.nextInt();
        }
        outputWriter.flush();
    }

    private static Result computeAreas(int sides, double polygonArea) {
        double halfAngle = 360.0 / sides / 2.0;
        double triangleArea = polygonArea / sides;
        double playingAreaRadius = Math.sqrt(triangleArea / Math.tan(Math.toRadians(halfAngle)));
        double playingArea = Math.PI * playingAreaRadius * playingAreaRadius;
        double officialsArea = polygonArea - playingArea;

        double circumradius = computeHypotenuseLengthGivenAdjacentSide(playingAreaRadius, halfAngle);
        double outerCircleArea = Math.PI * circumradius * circumradius;
        double spectatorsArea = outerCircleArea - polygonArea;

        return new Result(spectatorsArea, officialsArea);
    }

    private static double computeHypotenuseLengthGivenAdjacentSide(double adjacentSide, double angleInDegrees) {
        return adjacentSide / Math.cos(Math.toRadians(angleInDegrees));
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