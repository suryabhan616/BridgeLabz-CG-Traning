package Day3;

import java.util.Scanner;

public class Water_Bill {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
        System.out.print("Enter water usage in kL: ");
        double usage = sc.nextDouble();
        double charge;

        if (usage <= 20) {
            charge = usage * 15;
        }
        else if (usage <= 50) {
            charge = (20 * 15) + (usage - 20) * 28;
        }
        else {
            charge = (20 * 15) + (30 * 28) + (usage - 50) * 42;
        }

        double rebate = 0;
        double levy = 0;

        if (usage < 15) {
            rebate = 100;
        }
        else if (usage > 60) {
            levy = charge * 0.12;
        }
        double total = charge + levy - rebate;

        System.out.printf("Usage Charge: Rs %.2f | ", charge);
        System.out.printf("Levy (12%%): Rs %.2f | ", levy);
        System.out.printf("Total: Rs %.2f%n", total);

}
}