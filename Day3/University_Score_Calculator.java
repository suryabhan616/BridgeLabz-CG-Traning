package Day3;
import java.util.Scanner;
public class University_Score_Calculator {
    public static void main(String[] args){
        System.out.print("Enter marks of 3 subjects: ");
        Scanner sc = new Scanner(System.in);
        int m1 = sc.nextInt();
        int m2 = sc.nextInt();
        int m3 = sc.nextInt();
        double percentage = (m1 + m2 + m3) / 3;
        double score = percentage / 10;

        String standing;
        standing = (m1 < 40 || m2 < 40 || m3 < 40) ? "Fail" : (score >=8.5 && m1 >=50 && m2 >=50 && m3 >=50) ? "First Division with Distinction" :
        (score >=6.0) ? "First Division" : (score >=4.0) ? "Pass" : "Fail";
        System.out.printf("Percentage: %.2f%% | Score: %.2f | Standing: %s", percentage, score, standing);
    }
}
