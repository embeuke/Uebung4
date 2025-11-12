package h3;

public class H3_main {

	public static void main(String[] args) {
		
		float celsiusFloat = 14.2F;
		float fahrenheitFloat = 4.3F;
		double celsiusDouble = 14.2;
		double fahrenheitDouble = 4.7;
		
		fahrenheitDouble = celsiusDouble * 9/5 + 32;
		fahrenheitFloat = celsiusFloat * 9/5 + 32;
		
		System.out.println("Fahrenheit (double) = " +fahrenheitDouble);
		System.out.println("Fahrenheit (fahrenheit) = " +fahrenheitFloat);

	}

}
