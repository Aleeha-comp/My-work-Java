import java.util.Scanner;
import java.util.Random;

public class MainMenu{
	public static void main(String[] args){
	Scanner input = new Scanner(System.in);
	Random random = new Random();
	int number;
	char ch;

	while (true){
	System.out.println("----> Main Menu (Assignment-2) <----");
	System.out.println("1 - Question-1");
	System.out.println("2 - Question-2");
	System.out.println("3 - Question-3");
	System.out.println("4 - Question-4");
	System.out.println("5 - Question-5");
	System.out.println("Press option (1-5) to execute the program and Press 0 to Exit");
	System.out.print("Enter your option : ");
	number = input.nextInt();
	input.nextLine();
	if (number == 0)
	  break;
	switch(number){
		case 1:
		  do{
		  System.out.println("----> Executing Question - 1 <----");
		  System.out.print("Enter a SSN : ");
		  String ssn = input.nextLine();

		  String syntax = "^(\\d{3}-\\d{2}-\\d{4})$";
		  
		  if (ssn.matches(syntax)){
		    System.out.println(ssn + " is a valid social security number.");
		  }
		  else{
		    System.out.println(ssn + " is an invalid social security number.");
		  }
		  
		  System.out.print("Do you want to execute this question again then press (y) otherwise press (b) to go to main menu : ");
		  ch = input.nextLine().charAt(0);
		  }
		  while (ch == 'y');
		
		  if (ch == 'b'){
		    break;
		  }
		break;

		case 2:
		  do{
		  System.out.println("----> Executing Question - 2 <----");
		  char ch1 = input.next().charAt(0);
		  char ch2 = input.next().charAt(0);

		  System.out.println("Enter two characters : " + ch1 + ch2);

		  switch(ch1){
		    case 'M':
		      System.out.print("Mathematics ");
		      break;
		    case 'C':
		      System.out.print("Computer Science ");
		      break;
		    case 'I':
		      System.out.print("Information Technology ");
		      break;
		    default:
		      System.out.print("Invalid input");
		  }

		  switch(ch2){
		    case '1':
		      System.out.print("Freshman");
		      break;
		    case '2':
		      System.out.print("Sophomore");
		      break;
		    case '3':
		      System.out.print("Junior");
		      break;
		    case '4':
		      System.out.print("Senoir");
		      break;
		    default:
		      System.out.println("Invalid Input");
		  }

		    System.out.print("\nDo you want to execute this question again then press (y) otherwise press (b) to go to main menu : ");
		    ch = input.next().charAt(0);
		  }
		    while (ch == 'y');
		
		    if (ch == 'b'){
		      break;
		    }
		    break;

		case 3:
		  do{
		  System.out.println("----> Executing Question - 3 <----");
		  char letter1 = (char) ('A' + random.nextInt(26));
		  char letter2 = (char) ('A' + random.nextInt(26));
	          char letter3 = (char) ('A' + random.nextInt(26));

		  int digit1 = random.nextInt(10); 
        	  int digit2 = random.nextInt(10); 
        	  int digit3 = random.nextInt(10); 
        	  int digit4 = random.nextInt(10);

		  System.out.println("Car's Plate Number : " + letter1 + letter2 + letter3 + " " + digit1 + digit2 + digit3 + digit4);

		  System.out.print("Do you want to execute this question again then press (y) otherwise press (b) to go to main menu : ");
		  ch = input.next().charAt(0);
		  }
		  while(ch == 'y');
		
		  if (ch == 'b'){
		    break;
		  }
		  break;

		case 4:
		  do{
		  System.out.println("----> Executing Question - 4 <----");
		  System.out.print("Enter a decimal number : ");
		  int num = input.nextInt();
		  System.out.print("The Binary value is : ");
		  int binary = 0;

		  if (num == 0){
	            System.out.println("Binary : " + binary);
		  }

		  else{
	  	    while (num > 0){
	    	      int remainder = num % 2;
	    	      binary = remainder;
	    	      num = num / 2;
	    	      System.out.print(binary);
	  	    }
		  }
		  System.out.print("\nDo you want to execute this question again then press (y) otherwise press (b) to go to main menu : ");
		  ch = input.next().charAt(0);
		  }
		  while (ch == 'y');
		
		  if (ch == 'b'){
		    break;
		  }
		  break;

		case 5:
		  do{
		  System.out.println("----> Executing Question - 5 <----");
		  int correctAnswer = 0;
		  int count = 0;

		  System.out.println("Global Warming Quiz");
		  System.out.println();
        	  System.out.println("Multiple choice questions.");
	
		  System.out.println("1. What is the primary cause of global warming?");
        	  System.out.println("    1. Natural climate cycles");
        	  System.out.println("    2. Greenhouse gases from human activities");
        	  System.out.println("    3. Changes in the sun's radiation");
        	  System.out.println("    4. Ocean currents");
        	  System.out.print("Your answer (1-4) : ");
		  int answer1 = input.nextInt();
		  correctAnswer = 2;
		  if (answer1 == correctAnswer){
	  	    count++;
		  }
		  System.out.println();

		  System.out.println("2. Which of the following is not a major greenhouse gas?");
		  System.out.println("    1. ozone");
	  	  System.out.println("    2. water vapour");
		  System.out.println("    3. methane");
		  System.out.println("    4. carbon dioxide");
		  System.out.print("Your answer (1-4) : ");
		  int answer2 = input.nextInt();
	          correctAnswer = 1;
	          if (answer2 == correctAnswer){
	            count++;
		  }
		  System.out.println();

		  System.out.println("3. Ultraviolet radiations from sunlight cause a reaction producing ______.");
		  System.out.println("    1. carbon monoxide");
		  System.out.println("    2. ozone");
		  System.out.println("    3. fluorides");
		  System.out.println("    4. sulphur dioxide");
		  System.out.print("Your answer (1-4) : ");
		  int answer3 = input.nextInt();
		  correctAnswer = 2;
		  if (answer3 == correctAnswer){
	  	   count++;
		  }
		  System.out.println();

		  System.out.println("4. How human activity has influenced global warming?");
		  System.out.println("    1. By planting more trees");
		  System.out.println("    2. By causing changing in gravitational force");
		  System.out.println("    3. By changing the radiative balance governing the Earth");
		  System.out.println("    4. By protecting environment");
		  System.out.print("Your answer (1-4) : ");
	          int answer4 = input.nextInt();
		  correctAnswer = 3;
		  if (answer4 == correctAnswer){
	  	    count++;
		  }
		  System.out.println();

		  System.out.println("5. What is the effect of global warming on sea levels?");
        	  System.out.println("    1. Rising sea levels");
        	  System.out.println("    2. No effect on sea levels");
        	  System.out.println("    3. Falling sea levels");
        	  System.out.println("    4. Sea levels fluctuate randomly");
        	  System.out.print("Your answer (1-4): ");
                  int answer5 = input.nextInt();
		  correctAnswer = 1;
		  if (answer5 == correctAnswer){
	  	    count++;
		  }
	          System.out.println();
	
		  if (count == 5){
	  	    System.out.println("Excellent");
		  }
		  else if (count == 4){
	  	    System.out.println("Very Good");
		  }
	          else if (count == 3 || count < 3){
	            System.out.println("Time to brush up on your knowledge of global warming.");
		  }

		  System.out.println("References : " + "BYJU'S" + " and " + "Brainly");
		  System.out.print("Do you want to execute this question again then press (y) otherwise press (b) to go to main menu : ");
		  ch = input.next().charAt(0);
		  }
		  while(ch == 'y');
		
		  if (ch == 'b'){
		    break;
		  }
		  break;
		}
	}
	
	input.close();
	}
}



		  