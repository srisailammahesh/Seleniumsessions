package methodCalling;

public class People {

	public static void t1() {
		System.out.println("t1 Method");
		t2();
	}
	public static void t2() {
		System.out.println("t2 Method");
		t3();
	}
	public static void t3() {
		System.out.println("t3 Method");
	}
	public static void main(String[] args) {
		System.out.println("Main Method");
		t1();
		

	}

}
