package javaInterviewQuestions;

public class StaticBlockQuestion5 {
	//It is possible to compile and run a java program without writing main() method 
	
	
	static int age = 39;
	static {
		System.out.println("Static 1");
	}
	static {
		System.out.println("Static 2");
	}
	static {
		System.out.println("Static 3");
	}

}
