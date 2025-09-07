package testingKeyords;

public class Car {
	int speed = 100;
	
	public Car() {
		this(500,1000);
		System.out.println("car -- default const");
	}
	
	public Car(int i) {
		System.out.println("car -- param const " + i);
	}
	
	public Car(int i ,int j) {
	
		System.out.println("CAR -- two param const " + (i+j));
	}
	
	public void start() {
		System.out.println("Start -- Car");
	}
	public void stop() {
		System.out.println("Stop -- Car");
	}

}
