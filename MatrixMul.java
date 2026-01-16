package AssignmentArray2D;

import java.util.Scanner;

public class MatrixMul {
	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);

	        // Read Matrix A
	        System.out.println("Enter rows and columns of Matrix A:");
	        int rowsA = scanner.nextInt();
	        int colsA = scanner.nextInt();
	        int[][] matrixA = new int[rowsA][colsA];
	        System.out.println("Enter elements of Matrix A:");
	        for (int i = 0; i < rowsA; i++) {
	            for (int j = 0; j < colsA; j++) {
	                matrixA[i][j] = scanner.nextInt();
	            }
	        }

	        // Read Matrix B
	        System.out.println("Enter rows and columns of Matrix B:");
	        int rowsB = scanner.nextInt();
	        int colsB = scanner.nextInt();
	        int[][] matrixB = new int[rowsB][colsB];
	        System.out.println("Enter elements of Matrix B:");
	        for (int i = 0; i < rowsB; i++) {
	            for (int j = 0; j < colsB; j++) {
	                matrixB[i][j] = scanner.nextInt();
	            }
	        }

	        // Check if multiplication is possible
	        if (colsA != rowsB) {
	            System.out.println("Matrix multiplication is not possible.");
	            return;
	        }

	        // Multiply matrices
	        int[][] result = multiplyMatrices(matrixA, matrixB);

	        // Print result
	        System.out.println("Resulting Matrix:");
	        printMatrix(result);
	    }

	    private static void printMatrix(int[][] result) {
			// TODO Auto-generated method stub
			
		}

		private static int[][] multiplyMatrices(int[][] matrixA, int[][] matrixB) {
			// TODO Auto-generated method stub
			return null;
		}

}
