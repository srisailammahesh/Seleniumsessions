package javaInterviewQuestions;

public class SwapStringWithOutUsingThiVar {

	public static void main(String[] args) {
		
		String a = "Hello";
		String b = "World";
		
		System.out.println("Before Swapping 2 strings ::");
		System.out.println("the value of a is: " + a);
		System.out.println("the value of b is: " + b);
		
		//1 append a and b:
		a = a+b; //HelloWorld
		
		//2 Store initial String a in String b:
		b = a.substring(0, a.length()-b.length());
		
		//3 Store initial String b in String a:
		a = a.substring(b.length());
		
		System.out.println("The values a and b after Swapping (2 strings) ::");
		System.out.println("the value of a is: " + a);
		System.out.println("the value of b is: " + b);
	}

}
