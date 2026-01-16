package AssignmentArray2D;
//count the number of even odd elements present in a 2D Array
import java.util.Scanner;
public class EvenOddCount {
	    public static void main(String[] args) {
	        try (Scanner scanner = new Scanner(System.in)) {
				int rows = scanner.nextInt();
				int cols = scanner.nextInt();
				int[][] arr = new int[rows][cols];

				for (int i = 0; i < rows; i++) {
				    for (int j = 0; j < cols; j++) {
				        arr[i][j] = scanner.nextInt();
				    }
				}

				int evenCount = 0;
				int oddCount = 0;

				for (int i = 0; i < rows; i++) {
				    for (int j = 0; j < cols; j++) {
				        if (arr[i][j] % 2 == 0) {
				            evenCount++;
				        } else {
				            oddCount++;
				        }
				    }
				}

				System.out.println("Even = " + evenCount);
				System.out.println("Odd = " + oddCount);
			}
	    }
	}


