import java.util.*;

public class CarLoan{
	public static void main(String[] args){
	Scanner scanner = new Scanner(System.in);
	
	double P = 1200000.0f;
	double annualRate = 12f;         // As percent
	int n = scanner.nextInt();
	double r = (annualRate / 100) / 12;
	double monthlyInstallment = (P * r * Math.pow(1 + r, n)) / (Math.pow(1 + r, n) - 1);
	
	System.out.println("Enter the loan amount (P): " + P);
	System.out.println("Enter the annual interest rate (as a percentage): " + annualRate + "%");
	System.out.println("Monthly Rate : " + r);
	System.out.println("Enter the loan term (n) in months: " + n);
	System.out.print("Hassan's monthly car loan installment is: Rs. ");
	System.out.printf("%8.4f", monthlyInstallment);
    }
}
	
