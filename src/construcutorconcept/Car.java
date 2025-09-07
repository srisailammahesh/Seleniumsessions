package construcutorconcept;

public class Car {
	
	String name;
	int price;
	String licenseNumber;
	String model;
	static final int wheels = 4;
	

	public Car(String name) {
			this.name = name;
	}

	public Car(String name, int price) {
		this.name = name;
		this.price = price;
	}
    
	public Car(String name, int price, String licenseNumber) {
		this.name = name;
		this.price = price;
		this.licenseNumber = licenseNumber;
	}
	
	

	public Car(String name, int price, String licenseNumber, String model) {
		this.name = name;
		this.price = price;
		this.licenseNumber = licenseNumber;
		this.model = model;
	}

	public static void main(String[] args) {
		Car c1 = new Car("Audi");
		Car c2 = new Car("BMW", 4567);
	    Car c3 = new Car("KIA", 76577, "KIA12345");
	    Car c4 = new Car("MG", 3424, "MG12345", "MGBOat");
	    
	    System.out.println(c1.name);
	    System.out.println(c2.name + " " + c2.price);
	    System.out.println(c3.name + " " + c3.price + " " + c3.licenseNumber);
	    System.out.println(c4.name + " " + c4.price + " " + c4.licenseNumber+ " " +c4.model);
	}
	
	

}
