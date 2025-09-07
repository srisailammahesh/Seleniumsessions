package methodCalling;

public class Customer {
	
	String name;
	int age;
	
	public void sendMail() {
		System.out.println("Send Mail");
		System.out.println(name);
		System.out.println(age);
	}
    public static void getMail() {
    	System.out.println("Get Mail");
    	Customer obj = new Customer();
    	
    	
    	obj.name = "Mahesh";
    	obj.age = 45;
    	
    	obj.sendMail();
		
	}
	public static void main(String[] args) {
		Customer.getMail();
      
	}

}
