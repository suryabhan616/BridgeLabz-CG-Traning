package Day5;
import java.util.Scanner;
public class Best_Profit {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of days: ");
        int days = sc.nextInt();
        int[] prices = new int[days];
        System.out.printf("Enter the prices for %d days:\n",days);
        for (int i = 0; i < days; i++) {
            prices[i] = sc.nextInt();
        }
        int minPrice = Integer.MAX_VALUE;
        int maxProfit = 0;
        for (int i = 0; i < days; i++) {
            if (prices[i] < minPrice) {
                minPrice = prices[i];
            } else if (prices[i] - minPrice > maxProfit) {
                maxProfit = prices[i] - minPrice;
            }
        }
        System.out.println("Maximum Profit: " + maxProfit);
    }
}