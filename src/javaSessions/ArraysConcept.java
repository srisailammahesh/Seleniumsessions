package javaSessions;

import java.util.Arrays;

public class ArraysConcept {

	public static void main(String[] args) {
		int i = 10;
	    i =20;
	    i =30;
	    System.out.println(i);
	    
	    //Using NEW keyword
	    
	    int a[] = new int [5];
	    a[0] = 10;
	    a[1] = 20;
	    a[2] = 30;
	    a[3] = 40;
	    a[4] = 50;
	    
       System.out.println("Length = " + a.length);
       System.out.println("Li= " + 0);
       System.out.println("Hi= " + (a.length-1));
	   System.out.println(a[0]);
	   System.out.println(a[3]);
	   //System.out.println(a[5]);//AIOB - ArrayIndexOutOfBoundsException
	   //System.out.println(a[-1]); //AIOB - ArrayIndexOutOfBoundsException
	   
	   //to print all the values of array need to use For Loop
	   System.out.println("********************************"); 
	   
	   for(int k = 0; k<=a.length-1; k++) {
		   System.out.println(a[k]);
	   }
	   
	   System.out.println("********************************"); 
	   //For Each Loop
	   for(int e : a) {
		   System.out.println(e);
	   }
	   
	   System.out.println("********************************"); 
	   
	   System.out.println(a);//[I@7c3df479
	   System.out.println(Arrays.toString(a)); //[10, 20, 30, 40, 50]
	   
	  System.out.println("********************************"); 
	  
	  int b[]= new int [100];
	  b[0]= 100;
	  b[3]= 400;
	  
	  System.out.println(b[0]);
	  System.out.println(b[1]);
	  System.out.println(b[2]);
	  System.out.println(b[3]);
	  System.out.println(Arrays.toString(b));
		  
	  System.out.println("********************************"); 
	  
	  //byte array
	  byte c[] = new byte [2]; //0-1
	  System.out.println(Arrays.toString(c));
	  c[0] = 10;
	  c[1] = 20;
	  System.out.println(Arrays.toString(c));
	  for(byte e : c) {
		  System.out.println(e);
	  }
	  System.out.println("********************************"); 
	  //double array
	  double d[] = new double [3]; //0-2
	  System.out.println(Arrays.toString(d));
	  d[0] = 10.23;
	  d[1] = 15.27;
	  d[2] = 10.99;
	  System.out.println(Arrays.toString(d));
	  for (double e :d) {
		  System.out.println(e);
	  }
	  
	  System.out.println("********************************"); 
	  
	  float t[] = new float[4];
	  System.out.println(Arrays.toString(t));
	  t[0] = 12.01f;
	  t[1] = 13.02f;
	  t[2] = 14.03f;
	  t[3] = 15.04f;
	  System.out.println(Arrays.toString(t));
	  for (float e: t) {
		  System.out.println(e);
	  }
	  
	  System.out.println("********************************"); 
	  char ch[]= new char[4];
	  System.out.println(Arrays.toString(ch));
	  ch[0] = 'z';
	  ch[1] = 'X';
	  ch[2] = '0';
	  ch[3] = '@';
	  System.out.println(Arrays.toString(ch));
	  for(char e : ch) {
		  System.out.println(e);
	  }
	  System.out.println("********************************"); 
	  String browser[]= new String [4];
	  System.out.println(Arrays.toString(browser));
	  browser[0] = "Chrome";
	  browser[1] = "Firefox";
	  browser[2] = "Edge";
	  browser[3] = "Safari";
	  System.out.println(Arrays.toString(browser));
	  
	  System.out.println("******"); 
	  
	  for(String e: browser) {
		  System.out.println(e);
		  if (e.equals("Edge")) {
			  System.out.println("Launch the Browser");
			  break;
		  }
	  }
	  
	  System.out.println("******"); 
	  //for: index loop
	  
	 for( int k=0 ; k<=browser.length-1 ; k++) {
		 System.out.println(browser[k]);
	 }
	  System.out.println("********************************"); 
	   
	  
	  Object empdata[] = new Object [5];
	  System.out.println(Arrays.toString(empdata));
	  empdata[0] = "Mahesh";
	  empdata[1] = 45;
	  empdata[2] = 45.44;
	  empdata[3] = 'M';
	  empdata[4] = true;
	  System.out.println(Arrays.toString(empdata));
	  
	  for(Object e : empdata) {
		  System.out.println(e);
	  }
	  
	  
	}

}
