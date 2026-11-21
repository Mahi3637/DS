public class ImageRestorationApp {

    public static int[][] restoreImage(int[][] image) {
        // todo

        int rows = image.length;
        int cols = image[0].length;
        int avg = 0;
        int count = 0;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {

                if (image[i][j] == -1) {
                    if (image[i - 1][j] != -1) {

                        avg += image[i][j];
                        count++;
                    }
                    if (image[i + 1][j] != -1) {

                        avg += image[i][j];
                        count++;
                    }
                    if (image[i][j - 1] != -1) {

                        avg += image[i][j];
                        count++;
                    }
                    if (image[i][j + 1] != -1) {

                        avg += image[i][j];
                        count++;
                    }
                    image[i][j] = avg / count;

                    int score = avg / count;
                }
            }
        }

        int[][] newMat = new int[rows][cols];
        image[rows][cols] = newMat;

        return null;
    }

    public static void main(String[] args) {
        SampleTestRunner.runAllTests();
    }
}

class MatrixHelper {

    public static int[][] copyMatrix(int[][] matrix) {
        if (matrix == null) {
            return null;
        }
        int rows = matrix.length;
        int[][] copy = new int[rows][];
        for (int r = 0; r < rows; r++) {
            int cols = matrix[r].length;
            copy[r] = new int[cols];
            for (int c = 0; c < cols; c++) {
                copy[r][c] = matrix[r][c];
            }
        }
        return copy;
    }

    public static boolean areMatricesEqual(int[][] a, int[][] b) {
        if (a == b) {
            return true;
        }
        if (a == null || b == null) {
            return false;
        }
        if (a.length != b.length) {
            return false;
        }
        for (int r = 0; r < a.length; r++) {
            if (a[r] == null || b[r] == null) {
                return false;
            }
            if (a[r].length != b[r].length) {
                return false;
            }
            for (int c = 0; c < a[r].length; c++) {
                if (a[r][c] != b[r][c]) {
                    return false;
                }
            }
        }
        return true;
    }

    public static void printMatrix(int[][] matrix) {
        if (matrix == null) {
            System.out.println("null");
            return;
        }
        for (int r = 0; r < matrix.length; r++) {
            String line = "";
            for (int c = 0; c < matrix[r].length; c++) {
                if (c > 0) {
                    line = line + "\t";
                }
                line = line + matrix[r][c];
            }
            System.out.println(line);
        }
    }
}

class SampleTestRunner {

    public static void runAllTests() {
        runSample1();
        runSample2();
    }

    private static void runSample1() {
        int[][] input = {
                { 10, -1, -1, 80 },
                { 30, 20, 40, 60 },
                { 90, 70, 50, -1 }
        };

        int[][] expected = {
                { 10, 25, 50, 80 },
                { 30, 20, 40, 60 },
                { 90, 70, 50, 50 }
        };

        executeTest("Sample 1 (3x4)", input, expected);
    }

    private static void runSample2() {
        int[][] input = {
                { -1, -1, -1 },
                { -1, -1, -1 }
        };

        int[][] expected = {
                { 0, 0, 0 },
                { 0, 0, 0 }
        };

        executeTest("Sample 2 (2x3 all corrupted)", input, expected);
    }

    private static void executeTest(String testName, int[][] input, int[][] expected) {
        System.out.println("=== " + testName + " ===");
        System.out.println("Input:");
        MatrixHelper.printMatrix(input);

        int[][] inputSnapshot = MatrixHelper.copyMatrix(input);
        int[][] actual = ImageRestorationApp.restoreImage(input);

        System.out.println("Actual Output:");
        MatrixHelper.printMatrix(actual);

        System.out.println("Expected Output:");
        MatrixHelper.printMatrix(expected);

        boolean passed = MatrixHelper.areMatricesEqual(actual, expected);
        boolean inputUnchanged = MatrixHelper.areMatricesEqual(input, inputSnapshot);

        System.out.println("Matches Expected: " + passed);
        System.out.println("Original Input Unchanged: " + inputUnchanged);
        System.out.println();
    }
}