package Day5;
import java.util.Scanner;
public class Saddle_Point {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of rows: ");
        int rows = sc.nextInt();
        System.out.print("Enter the number of columns: ");
        int cols = sc.nextInt();
        int[][] arr = new int[rows][cols];
        System.out.printf("Enter the elements of (%d x %d) matrix:\n",rows,cols);
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        boolean find = false;
        for (int i = 0; i < rows; i++) {
            int minRow = arr[i][0];
            int colIndex = 0;
            for (int j = 1; j < cols; j++) {
                if (arr[i][j] < minRow) {
                    minRow = arr[i][j];
                    colIndex = j;
                }
            }
            boolean isSaddlePoint = true;
            for (int k = 0; k < rows; k++) {
                if (arr[k][colIndex] > minRow) {
                    isSaddlePoint = false;
                    break;
                }
            }
            if (isSaddlePoint) {
                System.out.printf("Saddle Point: %d\n", minRow);
                find = true;
                break;
            }
        }
        if (!find) {
            System.out.println("No Saddle Point found.");
        }
        
    }
}
