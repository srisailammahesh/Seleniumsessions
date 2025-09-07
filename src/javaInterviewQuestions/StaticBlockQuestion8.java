package javaInterviewQuestions;

public class StaticBlockQuestion8 {
	
	static {
		System.out.println("Static Block");
	}
	
	{
		System.out.println("Instance Initialization Block");
	}
	StaticBlockQuestion8(){
		System.out.println("Constructor");
	}
	

	public static void main(String[] args) {
		System.out.println("Main Method");
		new StaticBlockQuestion8();

	}

}
