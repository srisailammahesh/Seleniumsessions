package oOP_Abstraction;

public abstract class Page {
	
	//abstract  & Non Abstract methods
	
	int price = 10;
	
	public Page() {
		System.out.println("PAGE--default const...");
	}
	
	public Page(int a) {
		System.out.println("PAGE--one param const..." + a);
	}
	
	public Page(int a, int b) {
		System.out.println("LP--two Param const..." + a+b);
	}
	
	
	public abstract void title();
	public abstract void url();
	
	public final void displaylogo() {
		System.out.println("page=== LOGO");
	}
	
	public void defaultLoadingTime() {
		System.out.println("page loading time 10 secs");
	}
	
	public static void footers() {
		System.out.println("page --Footers");
	}

}
