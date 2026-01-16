package AssignmentArray2D;

import java.util.Scanner;

public class IdentityMatrix {
	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);
	        int n = scanner.nextInt();
	        int[][] matrix = new int[n][n];

	        for (int i = 0; i < n; i++) {
	            for (int j = 0; j < n; j++) {
	                matrix[i][j] = scanner.nextInt();
	            }
	        }

	        if (isIdentity(matrix)) {
	            System.out.println("Yes");
	        } else {
	            System.out.println("No");
	        }
	    }

	    public static boolean isIdentity(int[][] matrix) {
	        int n = matrix.length;

	        for (int i = 0; i < n; i++) {
	            for (int j = 0; j < n; j++) {
	                if (i == j && matrix[i][j] != 1) {
	                    return false;
	                } else if (i != j && matrix[i][j] != 0) {
	                    return false;
	                }
	            }
	        }

	        return true;
	    }
	}


