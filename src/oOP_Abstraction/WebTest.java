package oOP_Abstraction;

public class WebTest {

	public static void main(String[] args) {
		
		LoginPage lp = new LoginPage(10,20);
		lp.title();
		lp.url();
		lp.defaultLoadingTime();
		lp.displaylogo();
		lp.doLogin("admin", "admin123");
		Page.footers();
		System.out.println(lp.price);

		//top casting
		//child class object can be refereed by parent abstract class ref variable
		
		Page p = new LoginPage();
		p.url();
		p.title();
		p.defaultLoadingTime();
		p.displaylogo();
		System.out.println(p.price);
	}

	 //Down Casting - N/A
}
