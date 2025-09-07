package javaSessions;

public class MathOperation {

	public static void main(String[] args) {
		System.out.println(10/2);//5
		System.out.println(9/2);//4
		System.out.println(9.0/2);//4.5
		System.out.println(9.0/2.0);//4.5
		System.out.println(9/2.0);//4.5
		System.out.println(0/9);//0
		System.out.println(9.0f/2);//4.5
		
		//System.out.println(9/0);//ArithmeticException
		//System.out.println(0/0);//ArithmeticException
		
		System.out.println(9.1/0);//infinity
		System.out.println(9.1f/0);//infinity
		System.out.println(9/0.0);//infinity
		System.out.println(9.0/0.0);//infinity
		
		System.out.println(0/0.0);//NaN - Not a Number
		System.out.println(0.0/0);//NaN - Not a Number
		System.out.println(0.0/0.0);//NaN - Not a Number
		System.out.println(0.0f/0.0f);//NaN - Not a Number
		
		
		System.out.println(4*5); //20
		System.out.println(5-4); //1
		System.out.println(9  %  2); //1
		System.out.println(8  %  2); //0
		System.out.println(20  %  7); //6
		
		
		//System.out.println((byte)20 /0);//ArithmeticException
		//System.out.println(20L /0); //ArithmeticException
	
	
	
	}

}
