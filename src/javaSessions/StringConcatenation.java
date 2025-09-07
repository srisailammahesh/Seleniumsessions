package javaSessions;

public class StringConcatenation {

	public static void main(String[] args) {
		int a = 100;
		int b = 200;
		
		String x = "Hello";
		String y = "Selenium";
		
		System.out.println(a+b);
		System.out.println(a+x);
		System.out.println(x+y);
		System.out.println(a+b+x+y);
		System.out.println(x+y+a+b);
		System.out.println(x+y+(a+b));
		System.out.println(x+a+y+b);
		
		double c = 22.35;
		double d = 23.75;
		System.out.println(c+d+x+y);
		System.out.println(c+d+x+y+a+b);
		System.out.println(c+d+x+y+(a+b));
		
		
		float f1 = 11.2f;
		float f2 = 12.3f;
		System.out.println(x+y+f1+f2);
		System.out.println(f1+f2+x+y);
		System.out.println(x+y+(f1+f2));
     
		
		char ch = 'a';
		System.out.println(x+ch);
		
		boolean flag = true;
		System.out.println(flag+x+y);
		
		int total = 1000;
		int fee = 200;
		System.out.println("Your bill Total is:" + total);
		System.out.println("Your bill fee is:" + fee);
		System.out.println("Your Final amount is:" + (fee+total));
		
		
		String p = "world";
		String Mobile = "8886849339";
		System.out.println("mobile number is :" + Mobile);
		
		System.out.println(10+20+30+"hello"+"world");
		System.out.println("hello"+"World"+10+20+30);
		System.out.println(12.33+23.44+"hello"+"World"+(10+20+30));
	}

}
