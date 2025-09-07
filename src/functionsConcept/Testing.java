package functionsConcept;

public class Testing {
	
	//Method Overloading: (poly - Many) + Morphism (forms): CompileTime Polymorphism
	//Method OverLoading
	//within the Same Class when you have multiple methods
	//1.with the same Name
	//2.with the Different number of parameters
	//3.with the different sequence of the Parameters
	//4.return type does not matter
	
	public void test() {//0 param
		System.out.println("Test Method");
	}
	
	public void test(int a) {//1 param
		System.out.println("Test Method" + a);
	}
	
	public void test(String a) {//1 param
		System.out.println("Test Method" + a);
	}
	
	public void test(int a , int b) {//2 param
		System.out.println("Test Method" + a+b);
	}
	
	public void test(int a , String b) {//2 param
		System.out.println("Test Method" + a+b);
	}
	
	public void test(String a , int b) {//2 param
		System.out.println("Test Method" + a+b);
	}
	
	
	
	//Login
	public void Login() {
		
	}
	
    public void Login(String un , String pwd) {
		
	}

    public void Login(String un , String pwd , int OTP) {
	 
    }
    public void Login(String un , String pwd , String socialMedia) {
    	
    }
    
    
    //Search
    
    public void search() {
    	
    }
    
    public void search(String Name) {
    	
    }

    public void search(String Name ,String Brand) {
	
    }
    public void search(String Name , String Brand, int price) {
    	
    }
    
    
//Payment
    
    public void makePayment(String UPI) {
    	
    }
    public void makePayment(String CC, int CVV) {
    	
    }
    public void makePayment(String cc, int cvv, int OTP) {
    	
    }
    public void makePayment(String un, String pwd, int Otp) {
    	
    }
    
    //Booking
    
    public void booking(String stPoint , String endPoint) {
    	
    }
    
    public void booking(String stPoint , String endPoint , String carType) {
    	
    }
    
    public void booking(String stPoint , String endPoint , String carType , int passengers) {
    	
    }

	public static void main(String[] args) {
		Testing obj = new Testing();
		obj.test();
		obj.test(10);
		obj.test("Mahesh");
		obj.test(10, 20);
		obj.test(10, "Srisailam");
		obj.test("Mahesh", 30);
		
		obj.Login();
		obj.Login("Mahesh", "Srisailam");
		obj.Login("Test", "Auto", 4540);
		obj.Login("Bhavishya", "Srisailam", "YouTube");
		
		obj.search();
		obj.search("Mobile");
		obj.search("Mobile", "Samsung");
		obj.search("Mobile", "Samsung", 20000);

	}

}
