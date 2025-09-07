package javaSessions;

public class SwitchCaseConcept {

	public static void main(String[] args) {
		String browser = "Chrome ";
		switch (browser.toLowerCase().trim()) {
		case "chrome" :
			System.out.println("Launch Chrome Browser");
			break;
		case "safari" :
			System.out.println("Launch safari Browser");
			break;
		case "edge" :
			System.out.println("Launch edge Browser");
			break;
		case "firefox" :
			System.out.println("Launch firefox Browser");
			break;
		case "brave" :
			System.out.println("Launch brave Browser");
			break;
		default:
			System.out.println("Pls pass the correct Browser");
			break;
		
		}
		
		//
		System.out.println("*****************************************");
      
		
		int days =1;
		switch (days) {
		case 1:
			System.out.println("MONDAY");
			break;
		case 2:
			System.out.println("Tue");
			break;
		case 3:
			System.out.println("Wed");
			break;
		case 4:
			System.out.println("Thu");
			break;
		case 5:
			System.out.println("Fri");
			break;
		case 6:
			System.out.println("Sat");
			break;
		case 7:
			System.out.println("Sun");
			break;

		default:
			System.out.println("Plase pass correct number");
			break;
		}
		
		//
		System.out.println("*****************************************");
		
		//byte, short, int : allowed in switch
		//Long is not allowed
//		long test = 10;
//		switch (test) {
//		case 1:
//			
//			break;
//
//		default:
//			break;
//		}
		
	System.out.println("*****************************************");
		
		
		//float & Double is not allowed
//		long test = 10;
//		switch (test) {
//		case 1:
//			
//			break;
//
//		default:
//			break;
//		}
		
	System.out.println("*****************************************");
	//boolean is not allowed
//	boolean flag = true;
//	switch (flag) {
//	case value:
//		
//		break;
//
//	default:
//		break;
//	}
	System.out.println("*****************************************");
	//char is allowed
	
	char ch = 'a';
	switch (ch) {
	case 'a':
		System.out.println("HII");
		break;

	default:
		break;
	}
	
	System.out.println("*****************************************");
	//vowels  a , e, i , o  , u
	
	char ch1 = 'A';
	
	String alpha = String.valueOf(ch1);
	switch (alpha.toLowerCase()) {
	case "a":
		System.out.println(ch1 +" is a vowel");
		break;
	case "e":
		System.out.println(ch1 +" is a vowel");
		break;
	case "i":
		System.out.println(ch1 +" is a vowel");
		break;
	case "o":
		System.out.println(ch1 +" is a vowel");
		break;
	case "u":
		System.out.println(ch1 +" is a vowel");
		break;

	default:
		System.out.println(ch1 +" is a consonant");
		break;
	}
	
	System.out.println("*****************************************");
	
	char th = 'a';
	switch (th) {
	case 97:
		System.out.println("MAggi");
		break;

	default:
		break;
	}
	
	}

}
