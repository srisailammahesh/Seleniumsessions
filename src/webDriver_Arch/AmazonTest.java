package webDriver_Arch;

public class AmazonTest {
	static WebDriver driver;

	public static void main(String[] args) {

		//Chrome/FireFox/Edge
		//top Casting
		//WebDriver driver = new WebDrivwer();
		
		//ChromeDriver driver = new ChromeDriver();
		//FireFoxDriver driver =  new FireFoxDriver();
		//EdgeDriver driver = new EdgeDriver();
		
		String browser = "FireFox";
		
		switch (browser) {
		case "Chrome":
			driver = new ChromeDriver();
			break;
		case "FireFox":
			driver = new FireFoxDriver();
			break;
		case "Edge":
			driver = new EdgeDriver();
			break;
		default:
			System.out.println("Invalid Browser");
			break;
		}
		
		
	    driver.get("www.eenadu.net");
	    String title = driver.getTitle();
	    System.out.println(title);
	    driver.findElement("Search");
	    driver.sendKeys("Search", "Iphone");
	    driver.click("Search Icon");
	    driver.Quit();
	    		
	}

}
