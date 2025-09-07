package javaInterviewQuestions;

public class StaticBlockQuestion4 {
	//how can we create objects if we make the constructor private
	
	int age ;
	
	static{
		StaticBlockQuestion4 obj1 = new StaticBlockQuestion4();
	}
	
	public static int createObject() {
		StaticBlockQuestion4 obj1 = new StaticBlockQuestion4();
		obj1.age = 45;
		return obj1.age;
	}
	private StaticBlockQuestion4() {
		age = 30;
	}
	public static void main(String[] args) {
		StaticBlockQuestion4 obj = new StaticBlockQuestion4();
		System.out.println(obj.age);

	}

}
