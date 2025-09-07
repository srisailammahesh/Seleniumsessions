package staticMethod;

public class Testing {

	public static void sendMail() {//0 param
		System.out.println("sendMail");
	}
	
	public static void sendMail(String subject) {//1 param
		System.out.println("sendMail" + subject );
	}
	
	public static void sendMail(String subject, String to) {//2 param
		System.out.println("sendMail" + subject + "" + to);
	}
	
	public static void sendMail(String subject, String to ,String cc) {//3 param
		System.out.println("sendMail"+ subject + "" + to + "" +cc);
	}
	
	public static void main(String[] args) {
		Testing.sendMail("MyMail", "Test@gmail.com", "Auto@gmail.com");

	}

}
