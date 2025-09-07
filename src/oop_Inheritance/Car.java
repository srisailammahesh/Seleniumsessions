package oop_Inheritance;

//Final class -- can not be Parent class : preventing Inheritance 

public class Car extends Vehicle {
	
	int speed = 100;
	public void start() {
		System.out.println("Car Start");
	}
	
	public void stop() {
		System.out.println("Car Stop");
	}
	
	public void refuel() {
		System.out.println("Car Refuel");
	}
	
	@Override
	public  void engine() {
		System.out.println("CAR--ENGINE");

	}
	
	//final method -- can not be overridden but can be inherited : prevent method overriding 
	public  final void restart() {
		System.out.println("CAR--Restart");

	}
	
	//Static Method: can not be overridden 
	
	public static void billing () {
		System.out.println("Car - Billing");
	}
	
	//private method : can not be overridden 
	private void locking() {
		System.out.println("Car --Locking ");
	}

}
