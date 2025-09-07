package staticMethod;

public class Employee {
	
	public void getMail() {
		System.out.println("getMail");
	}
	
	public static void sendMail() {
		System.out.println("sendMail");
	}

	
	//USer Method //caller Method
	//no Business Logic
	//void: no return coz of no buss Logic
	//Static
	//PSVM: String[]
	public static void main(String[] args) {
		//1. how to access non static method: need to create the object of the class
		Employee e1 = new Employee();
			e1.getMail();
			
			e1.sendMail();//The static method sendMail() from the type Employee should be accessed in a static way
		
			//2.how to access static method
			//a.callin in directly
			sendMail();
			//b.using the class name
			Employee.sendMail();

	}

}
