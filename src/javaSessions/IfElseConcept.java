package javaSessions;

public class IfElseConcept {

	public static void main(String[] args) {
	int a = 20;
	int b = 10;
	
	System.out.println(a>b);
	System.out.println(b>a);
	
	if(a>b) 
	    {
		    System.out.println("hii");
		}
		else
		{
			System.out.println("Hello");
		}
	
	//
//	if(true) {
//		System.out.println("Saipallavi");
//	}
//	else {//Deadcode
//		System.out.println("Rashmika");
//	}
		
//	if(false) {//Deadcode
//		System.out.println("Rashmika");
//	}
//	else {
//		System.out.println("Saipallavi");
//	}
	
 boolean flag = true;
 if(flag) {
	 System.out.println("Saipallavi");
 }
 else {
	 System.out.println("Rashmika");
 }
 
 
 
 
 //NESTED IF
  int num = 85;
  if(num>=90) {
	  
	  System.out.println("Grade A");
	    if(num>=95) {
	    	System.out.println("Eligible for Scholarship");
	    }
	         if (num==100) {
	        	 System.out.println("Grade A++");
	         }
	  
  }
  else {
	  System.out.println("NOT Eligible for Scholarship");
	 
  } 
       if(num<=80) {
    	   System.out.println("Grade B");
       } 
           if (num<=60) {
        	   System.out.println("Grade C");
           } 
              if (num<=35) {
            	  System.out.println("FAIL");
              }
   //
  
              else {
            	  System.out.println("You are not elgebile for 50% Scholarship");
              }
 
              System.out.println("__________$$$$______________");
//              String browser = "chrome";
//              if (browser.equals("chrome")) {
//            	  System.out.println("Launch chrome browser");  
//              }
//              if (browser.equals("firefox")) {
//            	  System.out.println("Launch firefox browser");  
//              }
//              if (browser.equals("safari")) {
//            	  System.out.println("Launch safari browser");  
//              }
//              if (browser.equals("Edge")) {
//            	  System.out.println("Launch Edge browser");  
//              }
//              else {
//            	  System.out.println("Plz pass the correct browser");
//              }
              
              String browser = "Opera";
              if (browser.equals("chrome")) {
        	  System.out.println("Launch chrome browser");  
              }
              else if (browser.equals("firefox")) {
            	  System.out.println("Launch firefox browser");  
                  }
              else if (browser.equals("safari")) {
            	  System.out.println("Launch firefox browser");  
                  }
              else if (browser.equals("Edge")) {
            	  System.out.println("Launch firefox browser");  
                  }
              else {
         	  System.out.println("Plz pass the correct browser");
           }
            	  
	}

}
