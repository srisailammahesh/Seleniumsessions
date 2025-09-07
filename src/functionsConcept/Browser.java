package functionsConcept;

public class Browser {
	
	//AC:WAF:
	//name: LaunchBrowser
	//input Param: String browserName
	//Logic: Launch the Browser
	//return: boolean
	//if browser is not found: return false
	
	public boolean launchBrowser(String browserName) {
		System.out.println("Trying to Launch Browser: "+ browserName);
		boolean isLaunched =true;
		
		
		switch (browserName.toLowerCase().trim()) {
		case "chrome":
			System.out.println("Chrome is Launched..");
			break;
		case "firefox":
			System.out.println("firefox is Launched..");
			break;
		case "edge":
			System.out.println("edge is Launched..");
			break;
		case "safari":
			System.out.println("safari is Launched..");
			break;

		default:
			System.out.println("browser is not found... pls pass the Correct browser");
			isLaunched = false;
			break;
		}
		
		return isLaunched ;
	}

	
	public boolean launchMyBrowser(String browserName) {
		System.out.println("Trying to Launch Browser: "+ browserName);
		
		switch (browserName.toLowerCase().trim()) {
		case "chrome":
			System.out.println("Chrome is Launched..");
			return true;
		case "firefox":
			System.out.println("firefox is Launched..");
			return true;
		case "edge":
			System.out.println("edge is Launched..");
			return true;
		case "safari":
			System.out.println("safari is Launched..");
			return true;

		default:
			System.out.println("browser is not found... pls pass the Correct browser");
			return false;
		}
		

	}
	
	public static void main(String [] args) {
		Browser obj = new Browser();
		boolean flag = obj.launchBrowser("Chrome");//call by Value
		System.out.println(flag);
		
		if(flag) {
			System.out.println("Enter the APP URL...");
		}
		System.out.println("**********************");
		boolean t = obj.launchMyBrowser("Opera");
		System.out.println(t);
		if(t) {
			System.out.println("Enter The APP URL");
		}
	}
}
