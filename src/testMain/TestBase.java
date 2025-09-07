package testMain;

public class TestBase {

	public static void main(String[] args) {
		System.out.println("Method 1");
		main("Mahesh");
		main(10);
		main(10,20);
	}
	
    public static void main(String args) {
    	System.out.println("Method 2");
	}

    public static void main( int a) {
    	System.out.println("Method 3");
    }
    public static void main(int a ,int b) {
    	System.out.println("Method 4");
    }
       
}


