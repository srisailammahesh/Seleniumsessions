package construcutorconcept;

public class Employee {
	
	String name;
	int age;
	double salary; 
	String dob;
	boolean isActive;
	char gender;
	
	
	//constructor of the class:
	//will help me to create the object on the basis of given requirement 
	//constructor will be called  when we create the object: depends on passing vales
	//constructor will have the same class name
	//duplicate constructor  are not allowed in the class 
	//but we can overload the constructor with different params
	//constructor will never return anything .. no return type, no void
	//constructor is not a function 
	//constructor should not have business Logic
	//business logic should be written in the function...and function will return something
	
	//function vs const..
	//function can have any name , but constructor will have the same name is its class name
	//function may or may not return but constructor.. will never return
	//no business logic in constructor ...business logic should be the function
	//constructor.. can not be static, function can be static
	//function will be called using object ref name or using the class, but constructor.. will be called  when we create the object
	//function / constructor... can be overloaded
	//constructor .. is preventing to create unnecessary objects , function will have business logic
	//constructor is used to init the instance variable using the keyword
	
	
//	public Employee () {//0 param
//		System.out.println("constructor... 0 param");
//		
//	}
//	
//	public Employee (int a) {//1 param
//		System.out.println("constructor... 1 param" + a);
//		
//	}
//	
//	public Employee (int a , String b) {//2 params
//		System.out.println("constructor... 2 params" + a+b);
//		
//	}
	public Employee (String name	, int age ) {
		this.name = name;
		this.age = age;
	}
	
	public Employee (String name	, int age , String dob) {
		this.name = name;
		this.age = age;
		this.dob = dob;
		
	}
	
	public Employee (String name	, int age , double  salary) {
		this.name = name;
		this.age = age;
		this.salary = salary;
		
	}
	
	public Employee (String name, int age , double  salary, String dob, boolean isActive, char gender) {
		this.name = name;
		this.age = age;
		this.salary = salary;
		this.dob = dob;
		this.isActive = isActive;
		this.gender = gender;
		
	}
	
	
	
	public static void main(String[] args) {
//		Employee e1 = new Employee ();
//		Employee e2 = new Employee (10);
//		Employee e3 = new Employee (20 , "Mahesh");
		
		Employee e1 = new Employee("Mahesh" , 45);
		System.out.println(e1.name + " " + e1.age + " " + e1.salary + " " + e1.gender + " " + e1.dob + " " + e1.isActive);
		e1.salary = 200000;
		e1.isActive = true;
		System.out.println(e1.name + " " + e1.age + " " + e1.salary + " " + e1.gender + " " + e1.dob + " " + e1.isActive);
	    e1.dob = "01-01-2000";
	    System.out.println(e1.name + " " + e1.age + " " + e1.salary + " " + e1.gender + " " + e1.dob + " " + e1.isActive);
	    e1.gender = 'M';
	    System.out.println(e1.name + " " + e1.age + " " + e1.salary + " " + e1.gender + " " + e1.dob + " " + e1.isActive);
	    //
	    Employee e2 = new Employee("Bhavishya" , 9 , "06/02/2016") ;
	    //
	    Employee e3= new Employee("Madhulika" , 39, 65.98,  "06/02/2016",true,'F');
	    System.out.println(e3.name + " " + e3.age + " " + e3.salary + " " + e3.gender + " " + e3.dob + " " + e3.isActive);
	}

}
