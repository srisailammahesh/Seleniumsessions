package classConcept;

public class Car {
	
	//Non Static Variable , instance Variable
	String name;
	int price;
	String licenseNumber;
	String Model;
	
	//class Variable , static Variable
	static final int wheels = 4; //object will never hold static variable 
	

	public static void main(String[] args) {
		
		int i =10; //Local Variable 
		//Local variable can not be Static
	
     Car c1 =  new Car();
     c1.name = "BMW";
     c1.price = 40;
     c1.licenseNumber = "BMW123ride";
     c1.Model = "X6";
   
     
     Car c2 =  new Car();
     c2.name = "Audi";
     c2.price = 50;
     c2.licenseNumber = "AYD123ride";
     c2.Model = "X9";
     
     
     Car c3 =  new Car();
     c3.name = "KiA";
     c3.price = 30;
     c3.licenseNumber = "KIA123ride";
     c3.Model = "X4";
   
     
     //How to access static variable
     // Access Directly 
     System.out.println(wheels);
     //Using the Class name
     System.out.println(Car.wheels);
     // using the object reference name -- Not Recommended
     System.out.println(c1.wheels);
     
     
     
     System.out.println(c1.name + " " + c1.licenseNumber + " " + c1.Model + " " + c1.price + " " + Car.wheels);
     System.out.println(c2.name + " " + c2.licenseNumber + " " + c2.Model + " " + c2.price + " " + Car.wheels);
     System.out.println(c3.name + " " + c3.licenseNumber + " " + c3.Model + " " + c3.price + " " + Car.wheels);
	}

}
