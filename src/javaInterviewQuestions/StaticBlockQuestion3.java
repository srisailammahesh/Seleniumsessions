package javaInterviewQuestions;

public class StaticBlockQuestion3 {
	
	//similarity and difference between static block  and static method
	
	static {
		System.out.println("static Block ");
	}
	
	public static void test() {
		System.out.println("Testing Method");
	}
	
	public static void cover() {
		System.out.println("cover Method");
		test();
	}
	

	public static void main(String[] args) {
		System.out.println("Main Method");
		test();
		StaticBlockQuestion3.test();
		cover();
		StaticBlockQuestion3.cover();

	}

}
