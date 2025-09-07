package methodCalling;

public class Employee {
	
	String name;
	int age;
	
	public void sendMail() {
		System.out.println("send Mail Method");
		
	}
	
    public static void getMail(Employee e2) {
    	System.out.println("Get Mail Method");
    	System.out.println(e2.name);
    	System.out.println(e2.age);
    	e2.sendMail();
    	
    	e2.name = "peter";
    	e2.age = 55;
    	
	}

	public static void main(String[] args) {
		Employee e1 = new Employee();
		e1.name ="Age";
		e1.age =45;
		
        Employee.getMail(e1);
        
        System.out.println(e1.name);
    	System.out.println(e1.age);
	}

}
