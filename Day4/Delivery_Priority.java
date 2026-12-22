package Day4;

import java.util.Scanner;

public class Delivery_Priority {
    public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);

        System.out.print("Fragile (Yes/No): ");
        String fragile = sc.next();

        System.out.print("Perishable (Yes/No): ");
        String perishable = sc.next();

        System.out.print("Express (Yes/No): ");
        String express = sc.next();

        System.out.print("Distance (km): ");
        int distance = sc.nextInt();

        int score = 0;

        score += fragile.equalsIgnoreCase("Yes") ? 40 : 0;
        score += perishable.equalsIgnoreCase("Yes") ? 50 : 0;
        score += express.equalsIgnoreCase("Yes") ? 30 : 0;
        score += distance > 200 ? 20 : 0;

        String tier = (score >= 80)
                ? "Tier-1 Urgent"
                : (score >= 40)
                ? "Tier-2 Fast"
                : "Tier-3 Standard";

        System.out.println("Priority Score: " + score + " | Tier: " + tier);

    }
}
