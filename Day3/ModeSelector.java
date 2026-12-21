package Day3;
import java.util.Scanner;
public class ModeSelector {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter season(S/W):");
        char season = sc.next().toUpperCase().charAt(0);
        System.out.println("Enter Room Temperature:");
        double temp = sc.nextDouble();
        String mode;

        if (season == 'S') {
            mode = (temp > 28) ? "High Cool" : (temp >= 23) ? "Eco Cool" : "Fan Only";

            System.out.println("Season: Summer");
        }
        else if (season == 'W') {
            mode = (temp < 16) ? "High Heat" :(temp <= 22) ? "Eco Heat" : "Fan Only";

            System.out.println("Season: Winter");
        }
        else {
            System.out.println("Invalid Season!");
            sc.close();
            return;
        }

        System.out.println("Temp: " + temp + " C -> Mode: " + mode);
    }
}
