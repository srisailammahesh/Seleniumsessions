package oOP_Abstraction;

public class LoginPage extends Page {
	
	int price = 50;
	
	public LoginPage() {
		System.out.println("LP--default const...");
	}
	
	public LoginPage(int a) {
		System.out.println("LP--one Param const..." + a);
	}
	
	public LoginPage(int a, int b) {
		System.out.println("LP--two Param const..." + a+b);
	}
	

	@Override
	public void title() {
		System.out.println("Login page -- Title");
		
	}

	@Override
	public void url() {
		System.out.println("Login page -- URL");
		
	}
	
	@Override
	public void defaultLoadingTime() {
		System.out.println("Login page loading time 5 secs");
	}
	
	public void doLogin(String un , String pwd) {
		System.out.println("Enter USer name " + un);
		System.out.println("Enter Password " + pwd);
		System.out.println("Click on Login Button");
		System.out.println("User is logged in");
	}

}
