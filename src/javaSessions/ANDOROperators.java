package javaSessions;

public class ANDOROperators {

	public static void main(String[] args) {
		//AND: & &&(Short circuit Operator)
		//OR: | ||
		
		boolean c1= true;
		boolean c2= false;
		boolean c3= false;
		boolean c4= true;
		
		if(c1 & c2 & c3 & c4) { //t & f & f & t => False
			System.out.println("Hello Selenium");
		}
		else {
		    System.out.println("Bye Selenium");
		}
		
		System.out.println("*******");
		
		if(c1 && c2 && c3 && c4) { //t && f => False
			System.out.println("Hello Java");
		}
		else {
		    System.out.println("Bye Java");
		}
		
		System.out.println("*******");
		if(c1 | c2 | c3 | c4) {
			System.out.println("Hello Python");
		}
		else
		{
			System.out.println("Bye Python");
		}
		System.out.println("*******");
		if(c1 || c2 || c3 || c4) {
			System.out.println("Hello JavaScript");
		}
		else
		{
			System.out.println("Bye JavaScript");
		}

	}

}
