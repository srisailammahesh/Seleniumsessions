package javaInterviewQuestions;

public class StaticBlockQuestion6 {
	// Can we initialize member variables with in static block?
	String name ;
	static int age ;
	static {
		StaticBlockQuestion6 e1 = new StaticBlockQuestion6();
		e1.name = "Mahesh";
		age = 45;
		
		System.out.println(e1.name + " " + e1.age);
	}
	

	public static void main(String[] args) {
	}

}
