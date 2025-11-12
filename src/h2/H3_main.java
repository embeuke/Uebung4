package h2;

public class H3_main {

	public static void main(String[] args) {
		
		boolean x = true;
		boolean y = true;
		boolean a = true;
		boolean b = true;
		boolean c = true;
		
		int input = 10;
		
		if (input == 10 || input == 11) {
			
			x = true;
		
		} else {
			
			x = false;
			
		}
		
		if (input == 11 || input == 1) {
			
			y = true;
			
		} else {
			
			y = false;
			
		}
		
		if (x == true && y == true) {
			
			a = true;
			
		} else {
			
			a = false;
			
		}
		
		if (x == true || y == true) {
			
			b = true;
			
		} else {
			
			b = false;
			
		}
		
		if (x == true && y == true) {
			
			c = false;
			
		} else if (x == true && y == false) {
			
			c = true;
			
		} else if (x == false && y == true) {
			
			c = false;
			
		} else if (x == false &&  y == false) {
			
			c = true;
			
		}
		
		System.out.println("input = " + input);
		System.out.println("x = " + x);
		System.out.println("y = " + y);
		System.out.println("a = " + a);
		System.out.println("b = " + b);
		System.out.println("c = " + c);

	}

}
