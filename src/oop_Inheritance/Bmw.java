package oop_Inheritance;


public class Bmw extends Car{
	
	/**
	 * methodOveriding // poly+Morphism : Dynamic (runtime)
	 * When we have a method in the parent class and the same method in the child class
	 * 1.with the same name
	 * 2.with the same number of parameters
	 * 3.with the same type of return
	 * 4.Use @Override annotation for overridden Methods
	 */
	int speed = 200;
	
	@Override
	public void start() {
		System.out.println("BMW Car Start -- PUSH");
	}
	
	public void autoParking() {
		System.out.println("BMW --autoParking");
	}
	
	public  void engine() {
		System.out.println("BMW --ENGINE");

	}
	//has -- a relationship : Composition 
	public void MyLoading() {
		System.out.println("BMW Loading method");
		Truck tr = new Truck();
		tr.Loading();
		
	}
	//Static -- individual
	//parent static -- child static -> method hiding
	public static void billing () {
		System.out.println("BMW - Billing");
	}
	
//	private void locking() {
//		System.out.println("BMW --Locking");
//	}

}
