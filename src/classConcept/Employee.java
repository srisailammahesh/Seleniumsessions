package classConcept;

public class Employee {
	//Class Properties , class variables
	String name;
	String designation;
	int id ;
	String deptartment;
	boolean isPermanent;
	

	public static void main(String[] args) {

  Employee obj = new Employee();
  //Employee - Class
  //obj - object reference variable
 //new Employee() - Object - RHS
  
  System.out.println(obj.name);
  System.out.println(obj.id);
  System.out.println(obj.isPermanent);
  
  System.out.println("*****************************");
  obj.name = "Mahesh";
  obj.designation = "QA Lead";
  obj.id = 45;
  obj.deptartment = "QA";
  obj.isPermanent = true;
  System.out.println(obj.name);
  System.out.println(obj.id);
  System.out.println(obj.designation);
  System.out.println(obj.deptartment);
  System.out.println(obj.isPermanent);
  
  System.out.println("*****************************");
  
  Employee e1 = new Employee();
  e1.name = "Bhavishya";
  e1.id = 37;
  e1.designation = "Manager";
  e1.deptartment = "Dev";
  e1.isPermanent = true;
  System.out.println(e1.name);
  System.out.println(e1.id);
  System.out.println(e1.designation);
  System.out.println(e1.deptartment);
  System.out.println(e1.isPermanent);
  
  System.out.println("*****************************");
  
	}


	

}
