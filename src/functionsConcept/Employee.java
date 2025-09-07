package functionsConcept;

public class Employee {
	//Methods-Function
	//cannot create function/Method inside Method
	//Create Method inside Class
	
	// Main Method: Caller Method
	public static void main(String[] args) {
		System.out.println("This is my Main Method");
		//Create the object  of this class
		Employee e1 = new Employee();
		e1.test();
		
		String n = e1.getTrainerName();
		System.out.println(n);
		if(n.equals("Mahesh")) {
			System.out.println("Lets Starting Teaching");	
		}
		else {
		     System.out.println();
		}
		//System.out.println(e1.getTrainerName());//Not Recommended approach 
		
		int m = e1.getMarks();
		System.out.println(m);
		
		boolean flag = e1.isElementExist();
		if(flag) {
			System.out.println("Click on it");
		}
		else {
			System.out.println("Element is not found");
		}
		
       int s1 = e1.add(10, 20);//Arguments - Values : call by Value
       System.out.println(s1);
       
       int s2 = e1.add(-90, -90);
       System.out.println(s2);
       
	}
	
	//2 no return but some return 
	
	//3.give me some input & some return 
	//parameters : 2
	public int add (int a , int b) { //parameters
		System.out.println("Adding two Numbers");
		int sum = a+b;
		return sum;
	}
	
	public int getNum() {
		return 100;
	}
	
	public void click(String element  ) {
		System.out.println("click on ele: " + element);
		
	}
	
	
	public void sendkeys (String element, String value) {
		System.out.println("file on ele: " +element+ "with value:" + value);
	}
	
	//return type : int
	public int getMarks() {
		System.out.println("Getting final Marks");
		int a = 10;
		int b = 20;
		int c = -5;
		int finalMarks = a+b+c;
		return finalMarks;
	}
	
	
	public String getTrainerName() {
		System.out.println("Getting Trainer Name: ");
		String name  = "Mahesh";
		return name;
	}
	
	
	//
	public boolean isElementExist() {
		System.out.println("Checking Element is Exist or not");
		return false;
		
	}
	
	
	
	
    //1. no input & no return
	//Name of the function is 'test'
	//no return : void : cannot return anything
	public void test() {
		System.out.println("This is my Test Method");
		
	}

}
