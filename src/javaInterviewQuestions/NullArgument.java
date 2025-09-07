package javaInterviewQuestions;

public class NullArgument {
	//Pass null argument with method overloading with String & object Types
	public static void main(String[] args) {
		test(null);
	}
	public static void test(Object o) {
		System.out.println("Object Argument");
	}
	public static void test(String s) {
		System.out.println("String Argument");
	}
//	public static void test(StringBuilder s) {
//		System.out.println("String Argument");
//	}
//	public static void test(StringBuffer s) {
//		System.out.println("String Argument");
//	}

}
