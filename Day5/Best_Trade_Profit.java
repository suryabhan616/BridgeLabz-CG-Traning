package Day5;
import java.util.Scanner;
public class Best_Trade_Profit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of days: ");
        int days = sc.nextInt();
        System.out.printf("Enter the prices for %d days:\n", days);
        int[] prices = new int[days];
        for (int i = 0; i < days; i++) {
            prices[i] = sc.nextInt();
        }
        int minPrice = prices[0];
        int maxProfit = 0;
        int buyPrice = 0;
        int sellPrice = 0;
        for (int i = 1; i < prices.length; i++) {
            int profit = prices[i] - minPrice;
            if (profit > maxProfit) {
                maxProfit = profit;
                buyPrice = minPrice;
                sellPrice = prices[i];
            }
            if (prices[i] < minPrice) {
                minPrice = prices[i];
            }
        }
        if (maxProfit > 0) {
            System.out.println("Best Trade Profit: Rs " + maxProfit
                    + " (Buy @ Rs " + buyPrice
                    + ", Sell @ Rs " + sellPrice + ")");
        } else {
            System.out.println("Best Trade Profit: Rs 0 (No Profit Possible)");
        }
    }
}