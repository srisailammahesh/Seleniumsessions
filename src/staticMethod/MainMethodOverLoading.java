package staticMethod;

public class MainMethodOverLoading {

	
	//PSWM: String[]
	public static void main(String a [] ) {
		System.out.println("This is my main Method");
	}
	public static void main(int a ) {
		System.out.println("main" + a);
	}
	public static void main(int a,int b ) {
		System.out.println("main" + a+b);
	}
	public static void main(int a , String b ) {
		System.out.println("main" + a+b);
	}

}
