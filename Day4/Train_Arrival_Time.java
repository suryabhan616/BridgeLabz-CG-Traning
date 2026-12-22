package Day4;
import java.util.Scanner;
public class Train_Arrival_Time {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter departure time (HH:MM): ");
        String[] time = sc.next().split(":");

        int hour = Integer.parseInt(time[0]);
        int minute = Integer.parseInt(time[1]);
        System.out.print("Enter travel duration in minutes: ");
        int duration = sc.nextInt();
        int totalMinutes = hour * 60 + minute + duration;
        int days = totalMinutes / 1440;
        int remaining = totalMinutes % 1440;
        int arrivalHour = remaining / 60;
        int arrivalMinute = remaining % 60;

        System.out.printf("Arrival Time: %02d:%02d (+%d %s)%n",
                arrivalHour, arrivalMinute, days,
                days == 1 ? "day" : "days");

    }
}
