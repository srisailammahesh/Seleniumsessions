package webDriver_Arch;

public class FireFoxDriver implements WebDriver {
	
	public FireFoxDriver() {
		System.out.println("Launch FireFox browser");
	}

	@Override
	public void get(String URL) {
		System.out.println("Launch URL" + URL);
		
	}

	@Override
	public String getTitle() {
		
		return  "My Title";
	}

	@Override
	public void findElement(String ele) {
		System.out.println("Find The Element: "+ ele);
		
	}

	@Override
	public void click(String ele) {
		System.out.println("Clickng on Element: " + ele);
		
	}

	@Override
	public void sendKeys(String ele, String value) {
		System.out.println("Enetering the value in ele: "+ ele + " value == " + value);
		
	}

	@Override
	public void Quit() {
		System.out.println("Close Browser");
		
	}


}
