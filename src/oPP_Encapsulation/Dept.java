package oPP_Encapsulation;

public class Dept {

	public static void main(String[] args) {
//		Employee e1 = new Employee();
//		e1.setName("Mahesh");
//		e1.setAge(16);
//		e1.setSalary(23.44);
//		e1.setActive(true);
		
	//	System.out.println(e1.getName() + " " + e1.getAge() + " " + e1.getSalary() + " " +e1.isActive());

		Employee e1 = new Employee("Mahesh", 45, 55.56, false);
		System.out.println(e1.getName() + " " + e1.getAge() + " " + e1.getSalary() + " " +e1.isActive());
		
		e1.setAge(46);
    	e1.setSalary(63.44);
    	e1.setActive(true);
    	System.out.println(e1.getName() + " " + e1.getAge() + " " + e1.getSalary() + " " +e1.isActive());
	}

}
