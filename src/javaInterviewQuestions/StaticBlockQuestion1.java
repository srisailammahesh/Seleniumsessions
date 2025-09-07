package javaInterviewQuestions;

public class StaticBlockQuestion1 {
	//Explain Static blocks in Java
	static {
		System.out.println("static Block 1");
	}
	static {
		System.out.println("static Block 2");
	}
	static {
		System.out.println("static Block 3");
	}

	public static void main(String[] args) {
		System.out.println("main Method");
	}
	static {
		System.out.println("static Block 4");
	}

}
