package staticMethod;

public class A {

	public static void main(String[] a) {
		System.out.println("A --- Main");
        //calling B class main method
		String test[] = {"Chrome", "firefox", "Safari"};
		String rest[] = {"Unix", "Windows", "imac"};
		B.main(test);
		B.main(test, rest);
	}

}
