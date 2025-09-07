package methodCalling;

public class Browser {
	
	public void m1() {
		System.out.println("M1 Method");
		m2();
	}
	
    public void m2() {
    	System.out.println("M2 Method");
    	m3();
	}

   public void m3() {
	   System.out.println("M3 Method");
	  // m1();
    }

	public static void main(String[] args) {
		System.out.println("Main Method");
		Browser obj = new Browser();
		obj.m1();

	}

}
