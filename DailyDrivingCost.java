import java.util.*;

public class DailyDrivingCost{	
	public static void main(String[] args){
	Scanner input = new Scanner(System.in);	
	System.out.print("Total miles driven per day: ");
        double milesPerDay = input.nextDouble();

        System.out.print("Cost per gallon of gasoline: Rs. ");
        double costPerGallon = input.nextDouble();

        System.out.print("Average miles per gallon: ");
        double milesPerGallon = input.nextDouble();

        System.out.print("Parking fees per day: ");
        double parkingFees = input.nextDouble();

        System.out.print("Tolls per day: ");
        double tollsPerDay = input.nextDouble();

        // Calculate the fuel cost per day
        double fuelCostPerDay = (milesPerDay / milesPerGallon) * costPerGallon;

        // Calculate the total daily driving cost
        double totalDailyCost = fuelCostPerDay + parkingFees + tollsPerDay;
        System.out.printf("Your total daily driving cost is: Rs. %.2f%n", totalDailyCost);

        // Calculate carpool savings
        double carpoolSavings = totalDailyCost / 2;
        System.out.printf("If you carpool with 1 other person, your daily cost could be reduced to: Rs. %.2f%n", carpoolSavings);
    }
}