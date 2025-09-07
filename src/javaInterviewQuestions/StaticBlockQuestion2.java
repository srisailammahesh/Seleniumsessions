package javaInterviewQuestions;

public class StaticBlockQuestion2 {
//How  can we run a java program without making any object
	
	
	
	
	
	static {
		System.out.println("static Block ");
	}
	
	public static void test() {
		System.out.println("Testing Method");
	}
	public static void main(String[] args) {
		System.out.println("Main Method");
		test();
		StaticBlockQuestion2.test();

	}

}
