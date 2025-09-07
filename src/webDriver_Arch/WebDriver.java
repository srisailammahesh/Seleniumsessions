package webDriver_Arch;

public interface WebDriver {
	
	public void get(String URL);
	public String getTitle();
	public void findElement(String ele);
	public void click (String ele);
	public void sendKeys(String ele,String value);
	public void Quit();
	

}
