import java.util.Scanner;

public class ElementaryRowOperations {

    // Print the matrix
    public static void printMatrix(double[][] matrix) {
        for (double[] row : matrix) {
            for (double val : row) {
                if (Math.abs(val) < 1e-9) val = 0.0; // avoid -0.00
                System.out.printf("%8.2f", val);
            }
            System.out.println();
        }
        System.out.println();
    }

    // Swap two rows
    public static void swapRows(double[][] matrix, int row1, int row2) {
        double[] temp = matrix[row1];
        matrix[row1] = matrix[row2];
        matrix[row2] = temp;
        System.out.printf("m%d ↔ m%d%n", row1 + 1, row2 + 1);
    }

    // Multiply a row by a scalar
    public static void multiplyRow(double[][] matrix, int row, double scalar) {
        for (int i = 0; i < matrix[row].length; i++) {
            matrix[row][i] *= scalar;
        }
        System.out.printf("m%d → (%.2f)m%d%n", row + 1, scalar, row + 1);
    }

    // Add a multiple of one row to another
    public static void addMultipleOfRow(double[][] matrix, int sourceRow, int targetRow, double scalar) {
        for (int i = 0; i < matrix[targetRow].length; i++) {
            matrix[targetRow][i] += scalar * matrix[sourceRow][i];
        }
        System.out.printf("m%d → m%d + (%.2f)m%d%n", targetRow + 1, targetRow + 1, scalar, sourceRow + 1);
    }

    // Convert matrix to Reduced Row Echelon Form (RREF)
    public static void toRREF(double[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int lead = 0;

        for (int r = 0; r < rows; r++) {
            if (lead >= cols) return;

            int i = r;
            while (Math.abs(matrix[i][lead]) < 1e-9) {
                i++;
                if (i == rows) {
                    i = r;
                    lead++;
                    if (lead == cols) return;
                }
            }

            // Swap to move pivot into place
            if (i != r) {
                swapRows(matrix, i, r);
                printMatrix(matrix);
            }

            // Normalize pivot row
            double pivot = matrix[r][lead];
            if (Math.abs(pivot) > 1e-9) {
                multiplyRow(matrix, r, 1.0 / pivot);
                printMatrix(matrix);
            }

            // Eliminate other rows
            for (i = 0; i < rows; i++) {
                if (i != r) {
                    double factor = -matrix[i][lead];
                    if (Math.abs(factor) > 1e-9) {
                        addMultipleOfRow(matrix, r, i, factor);
                        printMatrix(matrix);
                    }
                }
            }
            lead++;
        }
    }

    // Main method
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        int rows = sc.nextInt();

        System.out.print("Enter number of columns: ");
        int cols = sc.nextInt();

        double[][] matrix = new double[rows][cols];

        System.out.println("Enter matrix values row by row:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = sc.nextDouble();
            }
        }

        System.out.println("\nOriginal Matrix:");
        printMatrix(matrix);

        toRREF(matrix);

        System.out.println("Final Reduced Row Echelon Form:");
        printMatrix(matrix);

        sc.close();
    }
}

