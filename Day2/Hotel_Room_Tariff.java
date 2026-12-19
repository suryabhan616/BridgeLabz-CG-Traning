package Day2;
import java.util.Scanner;
public class Hotel_Room_Tariff {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        char room = sc.next().charAt(0);
        int nights = sc.nextInt();
        String peak = sc.next();
        String weekend = sc.next();
        String breakfast = sc.next();

        double base = (room == 'S') ? 2500 :
                      (room == 'D') ? 4000 :
                      (room == 'U') ? 7000 : 0;

        double rate = (peak.equalsIgnoreCase("Yes")) ? base * 1.25 : base;

        rate += (weekend.equalsIgnoreCase("Yes")) ? 500 : 0;
        rate += (breakfast.equalsIgnoreCase("Yes")) ? 350 : 0;

        double total = rate * nights;

        System.out.printf("Nightly Rate : Rs %.2f%n", rate);
        System.out.printf("%d-Night Total: Rs %.2f", nights, total);
    }
}
