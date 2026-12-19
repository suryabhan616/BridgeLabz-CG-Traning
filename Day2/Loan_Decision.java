package Day2;
import java.util.Scanner;
public class Loan_Decision {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter credit score: ");
        int score = sc.nextInt();
        System.out.print("Enter annual income: ");
        double income = sc.nextDouble();
        System.out.print("Enter total debt: ");
        double debt = sc.nextDouble();

        String result = (score < 600) ? "Rejected" :(score >= 750 && debt <= 40) ? "Approved (Prime 9.0%)" :(score >= 600 && score <= 749 && debt <= 35 && income >= 400000) ? "Approved (Standard 11.5%)" :"Manual Review";
        System.out.println("Loan Decision: " + result);
    }
}
