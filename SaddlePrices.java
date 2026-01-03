public class SaddlePrices {

    public static void main(String[] args) {
        // Sample 2D array of prices
        int[][] prices = {
                { 1, 2, 3, 4 },
                { 5, 6, 7, 8 },
                { 9, 10, 11, 12 },
                { 13, 14, 15, 16 }
        };

        System.out.println("2D Price Array:");
        displayArray(prices);

        System.out.println("\nFinding Saddle Points (Min in row, Max in column):");
        findAndDisplaySaddlePoints(prices);
    }

    // Method to display the 2D array
    public static void displayArray(int[][] array) {
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                System.out.print(array[i][j] + "\t");
            }
            System.out.println();
        }
    }

    // Method to find and display saddle points
    public static void findAndDisplaySaddlePoints(int[][] array) {
        boolean foundSaddle = false;

        // Check each element
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                if (isSaddlePoint(array, i, j)) {
                    System.out.println("Saddle Point found at [" + i + "][" + j +
                            "] with value: " + array[i][j]);
                    foundSaddle = true;
                }
            }
        }

        if (!foundSaddle) {
            System.out.println("No saddle points found in the array.");
        }
    }

    // Method to check if an element is a saddle point
    public static boolean isSaddlePoint(int[][] array, int row, int col) {
        int value = array[row][col];

        // Check if it's the minimum in its row
        for (int j = 0; j < array[row].length; j++) {
            if (array[row][j] < value) {
                return false;
            }
        }

        // Check if it's the maximum in its column
        for (int i = 0; i < array.length; i++) {
            if (array[i][col] > value) {
                return false;
            }
        }

        return true;
    }
}

