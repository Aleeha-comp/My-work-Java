import java.util.Scanner;

public class ReverseNumber {
	public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a five-digit number: ");
        int number = scanner.nextInt();
        
        if (number < 10000 || number > 99999) {
            System.out.println("Please enter a valid five-digit number.");
        } else {
        
	int reversedNumber = 0;

        while (number != 0) {
	  int digit = number % 10;  
          reversedNumber = reversedNumber * 10 + digit; 
          number = number / 10; 
	}

            System.out.println("Reversed number: " + reversedNumber);
        }
    }
}