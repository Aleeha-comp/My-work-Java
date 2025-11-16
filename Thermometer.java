public class Thermometer{
	public static void main(String[] args){
	double celsius = 32;
	double fahrenheit;
	double kelvin;

	fahrenheit = (9.0 / 5.0 * celsius) + 32;
	kelvin = celsius + 273.15;

	System.out.println("Temperature in Celsius : " + celsius);
	System.out.println("Temperature in fahrenheit : " + fahrenheit);
	System.out.println("Temperature in kelvin : " + kelvin);
	}
}
