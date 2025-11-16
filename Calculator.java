public class Calculator{
	public static void main(String[] args){
	int monthlyEarning = 50000;
	int monthlyExpenses = 37500;
	int laptopCost = 100000;

	int monthlySavings = monthlyEarning - monthlyExpenses;
	int monthsRequired = (int) Math.ceil(laptopCost / monthlySavings);

	System.out.println("Ahmed's monthly savings: Rs. " + monthlySavings);
        System.out.println("Months required to save for the laptop: " + monthsRequired);
	}
}