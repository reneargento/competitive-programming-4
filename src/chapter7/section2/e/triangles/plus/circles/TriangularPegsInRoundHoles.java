package chapter7.section2.e.triangles.plus.circles;

import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.StringTokenizer;

/**
 * Created by Rene Argento on 30/12/2026.
 */
public class TriangularPegsInRoundHoles {

    public static void main(String[] args) throws IOException {
        FastReader.init();
        OutputWriter outputWriter = new OutputWriter(System.out);

        double[] diameters = new double[FastReader.nextInt()];
        for (int i = 0; i < diameters.length; i++) {
            diameters[i] = FastReader.nextDouble();
        }

        int pegs = FastReader.nextInt();
        for (int p = 0; p < pegs; p++) {
            double[] sideLengths = new double[3];
            for (int i = 0; i < sideLengths.length; i++) {
                sideLengths[i] = FastReader.nextDouble();
            }

            char pegName = (char) ('A' + p);
            List<Integer> fittingHoles = computeFittingHoles(diameters, sideLengths);
            if (fittingHoles.isEmpty()) {
                outputWriter.printLine(String.format("Peg %c will not fit into any holes", pegName));
            } else {
                outputWriter.print(String.format("Peg %c will fit into hole(s):", pegName));
                for (int holeId : fittingHoles) {
                    outputWriter.print(" " + holeId);
                }
                outputWriter.printLine();
            }
        }
        outputWriter.flush();
    }

    private static List<Integer> computeFittingHoles(double[] diameters, double[] sideLengths) {
        List<Integer> fittingHoles = new ArrayList<>();
        Arrays.sort(sideLengths);
        double pegDiameter;
        if (sideLengths[2] * sideLengths[2] > sideLengths[0] * sideLengths[0] + sideLengths[1] * sideLengths[1]) {
            pegDiameter = sideLengths[2];
        } else {
            pegDiameter = radius(sideLengths[0], sideLengths[1], sideLengths[2]) * 2;
        }

        for (int i = 0; i < diameters.length; i++) {
            if (pegDiameter <= diameters[i]) {
                fittingHoles.add(i + 1);
            }
        }
        return fittingHoles;
    }

    private static double radius(double edgeLength1, double edgeLength2, double edgeLength3) {
        double area = triangleArea(edgeLength1, edgeLength2, edgeLength3);
        return (edgeLength1 * edgeLength2 * edgeLength3) / (4 * area);
    }

    private static double triangleArea(double edgeLength1, double edgeLength2, double edgeLength3) {
        double semiPerimeter = (edgeLength1 + edgeLength2 + edgeLength3) / 2;
        return Math.sqrt(semiPerimeter * (semiPerimeter - edgeLength1)
                * (semiPerimeter - edgeLength2)
                * (semiPerimeter - edgeLength3));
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