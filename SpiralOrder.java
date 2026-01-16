package AssignmentArray2D;

import java.util.Scanner;

public class SpiralOrder {
	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);
	        int rows = scanner.nextInt();
	        int cols = scanner.nextInt();
	        int[][] matrix = new int[rows][cols];

	        for (int i = 0; i < rows; i++) {
	            for (int j = 0; j < cols; j++) {
	                matrix[i][j] = scanner.nextInt();
	            }
	        }

	        printSpiral(matrix);
	    }

	    public static void printSpiral(int[][] matrix) {
	        int top = 0;
	        int bottom = matrix.length - 1;
	        int left = 0;
	        int right = matrix[0].length - 1;

	        while (top <= bottom && left <= right) {
	            // Print top row
	            for (int i = left; i <= right; i++) {
	                System.out.print(matrix[top][i] + " ");
	            }
	            top++;

	            // Print right column
	            for (int i = top; i <= bottom; i++) {
	                System.out.print(matrix[i][right] + " ");
	            }
	            right--;

	            // Print bottom row
	            if (top <= bottom) {
	                for (int i = right; i >= left; i--) {
	                    System.out.print(matrix[bottom][i] + " ");
	                }
	                bottom--;
	            }

	            // Print left column
	            if (left <= right) {
	                for (int i = bottom; i >= top; i--) {
	                    System.out.print(matrix[i][left] + " ");
	                }
	                left++;
	            }
	        }
	    }
	}


