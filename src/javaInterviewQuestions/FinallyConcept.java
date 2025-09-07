package javaInterviewQuestions;

public class FinallyConcept {

	public static void main(String[] args) {
	test1();
	test2();
	division();
	division1();
	}
	
	public static void test1() {
		try {
			System.out.println("inside Test1 method");
			throw new RuntimeException("testing");
		}catch(Exception e) {
			System.out.println("Inside Catch block");
			
		}
		
		finally {
			System.out.println("Inside finally Block");
		}
	}
     
	//
	public static void test2() {
		try {
			System.out.println("inside test2");
		}
		finally {
			System.out.println("inside Finally Block");
		}
	}
	
	//ArithmeticException
	
	public static void division() {
		int i = 10;
		
		try {
			System.out.println("Inside try Block - DIVISION");
			int k = i/0;
		}
		catch(ArithmeticException e) {
			System.out.println("inside Catch Block");
			System.out.println("divide by Zero Error");
		}
		finally {
			System.out.println("Execute this code even after any Exception");
		}
		
	}
	
	//
	
	public static void division1() {
		int i = 10;
		
		try {
			System.out.println("Inside try Block - DIVISION");
			int k = i/0;
		}
		catch(NullPointerException e) {
			System.out.println("inside Catch Block");
			System.out.println("divide by Zero Error");
		}
		finally {
			System.out.println("Execute this code even after any NullPointerException");
		}
		
	}
}
