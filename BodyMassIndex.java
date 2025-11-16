public class BodyMassIndex{
	public static void main(String[] args){
	int weight = 62;      //Weight in kg
	float height = 1.68f;     //Height in meters
	float BMI;
	
	System.out.println("Sara's weight = " + weight + " " + "kg");
	System.out.println("Sara's height = " + height + " " + "meters");
	
	BMI = weight / (height * height);
	System.out.println("Sara's Body Mass Index = " + BMI);
	}
}