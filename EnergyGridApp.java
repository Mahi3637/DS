public class EnergyGridApp {

    static int[][] blockEnergySum(int[][] grid, String[][] directions) {
        //TODO
        int rows = grid.length;
        int cols = grid[0].length;
        int [][] result = new int [rows][cols];

        for(int i = 0; i<rows; i++){
            for(int j = 0; j<cols; j++){
                
                String d = directions[rows][cols];

                int dr = 0;
                int dc = 0;

                if ("NE".equals(d)) {
                    dr = -1;
                    dc = 1;
                } else if ("NW".equals(d)) {
                    dr = -1;
                    dc = -1;
                } else if ("SE".equals(d)) {
                    dr = 1;
                    dc = 1;
                } else if ("SW".equals(d)) {
                    dr = 1;
                    dc = -1;
                }
            }
        }


        return null;
    }

    public static void main(String[] args) {
        EnergySampleRunner.runSampleTest();
    }
}

class GridHelper {

    public static int[][] copyIntGrid(int[][] matrix) {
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

    public static String[][] copyStringGrid(String[][] matrix) {
        if (matrix == null) {
            return null;
        }
        int rows = matrix.length;
        String[][] copy = new String[rows][];
        for (int r = 0; r < rows; r++) {
            int cols = matrix[r].length;
            copy[r] = new String[cols];
            for (int c = 0; c < cols; c++) {
                copy[r][c] = matrix[r][c];
            }
        }
        return copy;
    }

    public static boolean areIntGridsEqual(int[][] a, int[][] b) {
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

    public static void printIntGrid(int[][] matrix) {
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

    public static void printStringGrid(String[][] matrix) {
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

class EnergySampleRunner {

    public static void runSampleTest() {
        int[][] grid = {
            { 1, 2, 3, 4 },
            { 5, 6, 7, 8 },
            { 9, 10, 11, 12 },
            { 13, 14, 15, 16 }
        };

        String[][] directions = {
            { "SE", "SE", "SW", "NE" },
            { "SW", "SW", "NE", "SE" },
            { "NW", "SW", "NE", "NW" },
            { "SE", "NW", "SW", "NE" }
        };

        int[][] expected = {
            { 34, 21, 18, 4 },
            { 5, 15, 11, 8 },
            { 9, 23, 19, 21 },
            { 13, 23, 15, 16 }
        };

        System.out.println("=== Sample Test (4x4) ===");
        System.out.println("Input Grid:");
        GridHelper.printIntGrid(grid);

        System.out.println("Directions Map:");
        GridHelper.printStringGrid(directions);

        int[][] gridSnapshot = GridHelper.copyIntGrid(grid);
        String[][] dirSnapshot = GridHelper.copyStringGrid(directions);

        int[][] actual = EnergyGridApp.blockEnergySum(grid, directions);

        System.out.println("Actual Returned Energy Matrix:");
        GridHelper.printIntGrid(actual);

        System.out.println("Expected Energy Matrix:");
        GridHelper.printIntGrid(expected);

        boolean passed = GridHelper.areIntGridsEqual(actual, expected);
        boolean gridUnchanged = GridHelper.areIntGridsEqual(grid, gridSnapshot);
        boolean dirsUnchanged = areStringGridsEqual(directions, dirSnapshot);

        System.out.println("Matches Expected: " + passed);
        System.out.println("Input Grid Unchanged: " + gridUnchanged);
        System.out.println("Directions Map Unchanged: " + dirsUnchanged);
    }

    private static boolean areStringGridsEqual(String[][] a, String[][] b) {
        if (a == b) {
            return true;
        }
        if (a == null || b == null || a.length != b.length) {
            return false;
        }
        for (int r = 0; r < a.length; r++) {
            if (a[r] == null || b[r] == null || a[r].length != b[r].length) {
                return false;
            }
            for (int c = 0; c < a[r].length; c++) {
                if (a[r][c] == null ? b[r][c] != null : !a[r][c].equals(b[r][c])) {
                    return false;
                }
            }
        }
        return true;
    }
}