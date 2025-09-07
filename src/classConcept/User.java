package classConcept;

public class User {
	
	
	String name;
	int age;
	String city;
	

	public static void main(String[] args) {
		
		User u1 = new User();
		u1.name = "Mahesh";
		u1.age = 45;
		u1.city = "Dharmavaram";
		
		User u2 = new User();
		u2.name = "Madhulika";
		u2.age = 39;
		u2.city = "Renigunta";
		
		User u3 = new User();
		u3.name = "Bhavishya";
		u3.age = 9;
		u3.city = "Tirupathi";
		
		User u4 = new User();
		u4.name = "Srisailam Bhavishya";
		u4.age = 9;
		u4.city = "Bangalore";
		
		System.out.println(u1.name + " " +u1.age + " " +u1.city);
		System.out.println(u2.name + " " +u2.age + " " +u2.city);
		System.out.println(u3.name + " " +u3.age + " " +u3.city);
		System.out.println(u4.name + " " +u4.age + " " +u4.city);
		System.out.println("************************");
		u1=u2;
		System.out.println(u1.name + " " +u1.age + " " +u1.city);
		System.out.println(u2.name + " " +u2.age + " " +u2.city);
		System.out.println(u3.name + " " +u3.age + " " +u3.city);
		System.out.println("************************");
		u2=u3;
		System.out.println(u1.name + " " +u1.age + " " +u1.city);
		System.out.println(u2.name + " " +u2.age + " " +u2.city);
		System.out.println(u3.name + " " +u3.age + " " +u3.city);
		System.out.println("************************");
		u3=u1;
		System.out.println(u1.name + " " +u1.age + " " +u1.city);
		System.out.println(u2.name + " " +u2.age + " " +u2.city);
		System.out.println(u3.name + " " +u3.age + " " +u3.city);
		System.out.println("************************");
		u1=u2=u3=u4;
		System.out.println(u1.name + " " +u1.age + " " +u1.city);
		System.out.println(u2.name + " " +u2.age + " " +u2.city);
		System.out.println(u3.name + " " +u3.age + " " +u3.city);
		System.out.println(u4.name + " " +u4.age + " " +u4.city);
		System.out.println("************************");

	}

}
