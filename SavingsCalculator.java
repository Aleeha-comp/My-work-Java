import java.util.*;

public class SavingsCalculator{
	public static void main(String[] args){
	Scanner input = new Scanner(System.in);
	
	final int SOLAR_RATE = 7;
	final int COMPANY_RATE = 60;

	System.out.print("Number of units consumed from the solar system : ");
	int solarUnits = input.nextInt();
	System.out.print("Number of units consumed from the electricity from the company : ");
	int companyUnits = input.nextInt();

	int totalBill = (solarUnits + companyUnits) * COMPANY_RATE;
	System.out.println("Total bill if all the units were taken from the company = Rs." + totalBill);

	int actualBill = (solarUnits * SOLAR_RATE) + (companyUnits * COMPANY_RATE);
	System.out.println("Actual bill using both solar and company electricity = Rs." + actualBill);

	int savings = totalBill - actualBill;
	System.out.println("Savings Ali makes by using solar power = Rs." + savings);

	}
}

	

	
	
	