package testingKeyords;

public class Bmw extends Car{
	int speed= 200;
	
	public Bmw() {
		System.out.println("Bmw -- default const");
	}
	
	public Bmw(int i) {
		super(i);
		System.out.println("Bmw -- param const " + i);
	}
	
	public Bmw(int i ,int j) {
		super(100);
		System.out.println("Bmw -- two param const " + (i+j));
	}
	
	public void getFinalSpeed () {
		
		int carSpeed = super.speed;
		System.out.println("car Speed --> " + carSpeed);//100
		System.out.println(speed); //200
	}
	
	@Override
	public void start() {
		super.start();
		System.out.println("Start -- BMW");
	}
	
	
	public void display () {
		System.out.println(super.speed);//100
		System.out.println(speed);//200
		super.start();//car Start
		stop();//car stop
		start();//BMW Start
	}
	
	

}
