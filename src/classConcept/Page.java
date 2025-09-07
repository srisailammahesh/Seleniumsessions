package classConcept;

public class Page {
	
	String title;
	String partialurl;
	static String baseurl = "https://www.abc.com";
	int loadingTime;
	static final String logo = "nal.png";
	static final String footer = "help";
	
	
	

	public static void main(String[] args) {
	int bill = 200;
	final int days = 7;
	
	Page p1 = new Page();
	
	Page.baseurl = "https://www.abc.com";
	System.out.println(Page.baseurl);
	
	//QA
	Page.baseurl = "https://www.qa.abc.com";
	System.out.println(Page.baseurl);
	
	//Staging
	Page.baseurl = "https://www.staging.abc.com";
	System.out.println(Page.baseurl);
	

	}

}
