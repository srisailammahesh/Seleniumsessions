package oPP_Encapsulation;

public class Browser {
	
	public void launchBrowser() {
		System.out.println("launch Browser");
		checkBrowserVersion();
		checkOsCompatable();
		checkRAMSize();
		checkBrowserUpgrade();
		System.out.println("Browser is launched");
	}
	private void checkBrowserVersion() {
		System.out.println("checkBrowserVersion");
	}
	private void checkOsCompatable() {
		System.out.println("checkOsCompatable");
	}
	private void checkRAMSize() {
		System.out.println("checkRAMSize");
	}
	private void checkBrowserUpgrade() {
		System.out.println("checkBrowserUpgrade");
	}

}
