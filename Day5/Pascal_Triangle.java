package Day5;
import java.util.Scanner;
public class Pascal_Triangle {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of rows: ");
        int rows = sc.nextInt();
        int[] arr = new int[rows];
        for(int i = 0; i < rows; i++) {
            for (int j = i; j > 0; j--) {
                arr[j] = arr[j] + arr[j - 1];
            }
            arr[0] = 1;

            for (int j = 0; j <= i; j++) {
                System.out.print(arr[j] + " ");
            }

            System.out.println();
        }
    }
}
