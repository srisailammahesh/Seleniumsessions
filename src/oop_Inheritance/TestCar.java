package oop_Inheritance;

public class TestCar {

	public static void main(String[] args) {
		Bmw b = new Bmw();
		b.start();//Overridden method
		b.refuel();//inherited method
		b.stop();//inherited method
		b.autoParking();//individual Method
		System.out.println(b.speed);
		b.engine();
		b.MyLoading();
		b.restart();
		Bmw.billing();//parent class static  method can called using child class name but if child has the same static method  then child
		Car.billing();
		
		
		System.out.println("***********************");
		//
		Car c = new Car();
		c.start();
		c.refuel();
		c.stop();
		System.out.println(c.speed);
		c.engine();
		//c.billing();
		
		System.out.println("***********************");
		//
		Audi a = new Audi();
		a.start();
		a.refuel();
		a.stop();
		a.theftsafety();
		a.engine();
		//a.billing();
		
		System.out.println("***********************");
		/**
		 * child class object can be referred by parent class ref variable
		 * Top / Up casting
		 * Is_A Relationship
		 */
		Car c1 = new Bmw();
		c1.start();//Overridden method
		c1.refuel();//inherited method
		c1.stop();//inherited method
		//can not  access autoParking() --- individual method -- ref type check is failed 
		System.out.println(c1.speed); //100 -- car -- not applicable for variables 

		System.out.println("***********************");
		/**
		 * Down Casting
		 * parent class object can be referred by child class ref variable??
		 * DownCasting is not allowed in Java
		 */
		
		//Bmw b1 = new Car();
		//Bmw b1 = (Bmw) new Car(); //Car cannot be cast to class oop_Inheritance.Bmw
		
	}

}
