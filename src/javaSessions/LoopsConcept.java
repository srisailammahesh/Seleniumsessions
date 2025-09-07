package javaSessions;

public class LoopsConcept {

	public static void main(String[] args) {
		int i = 1;
		while(i<=10) {
			System.out.println(i);
			//i++;
			//++i;
			i=i+1;
		}
		System.out.println("______*************_______");
     while(true) {
    	System.out.println("Welocome to MY HOME");
    	break;
     }
     System.out.println("Hello Bhavishya");
     System.out.println("______*************_______");
     //
     int t = 1;
     while(t<=10) {
    	 System.out.println(t);
    	    if(t==5) {
    	    	System.out.println("Hello Mahesh");
    	    	//break;
    	    }
    		t++;  
    		//break;
     }
     
     System.out.println("______*************_______");
     
     int r = 1;
     while(r<=10) {
    	 System.out.println(r);
    	 if (r % 5 == 0) {
    		 System.out.println("Hello Srisailam");
    	 }
    	 r++;
    	 
     }
     System.out.println("______*************_______");
     int num=1;
     while(num<=10) {
    	 if (num%2==0) {
    		 System.out.println(num + " is even Number");
    	 }
    	 else {
    		 System.out.println(num + " is Odd Number");
    	 }
    	 num++;
     }
     //
     System.out.println("______*************_______");
     int n=1;
     while(n<=10) {
    	 if (n%2==1) {
    		 System.out.println(n + " is odd Number");
    	 }
    	 n++;     	 
     } 
     System.out.println("______*************_______");
     byte total = 1;
     while (total<=5) {
    	 System.out.println(total);
    	 total++;
     }
     System.out.println("______*************_______");
     double index = 1.1;
     while(index<5.5) {
    	 System.out.println(index);
    	 index++;
    	 
     }
     
     System.out.println("______*************_______");
     char ch = 'a';
     while(ch<='z') {
    	 System.out.println(ch);
    	 ch++;
    	 
     }
     
     System.out.println("______*************_______");
     char mh = 'a';
     while(mh<='z') {
    	 System.out.println(mh+" = " + (byte)mh);
    	 mh++;
    	 
     }
     
     System.out.println("______*************_______");
     for (int k =1 ; k<=10 ; k++ ) {
    	 System.out.println(k);
     }
     
     System.out.println("______*************_______");
     int a =1;
     for (; a<=10 ; a++ ) {
    	 System.out.println(a);
     }
     
     
     System.out.println("______*************_______");
     int b =1;
     for (; b<=10 ; ) {
    	 System.out.println(b);
    	 b++;
     }
     
//     System.out.println("______*************_______");
//     for (int k =1 ; k<=10 ; ) {
//    	 System.out.println(k);
//     }
     
     System.out.println("______*************_______");
     for (; ;  ) {
    	 System.out.println("Hello World");
    	 break;
     }
     
     System.out.println("______*************_______");
     for (int m =1 ; m<=10 ; m++ ) {
    	 if (m%2==0)System.out.println(m);
     }
     
     System.out.println("______*************_______");
     for (ch ='a' ; ch<='z' ; ch++ ) {
    	 System.out.println(ch);
     }
     System.out.println("______*************_______");
     for (int u= 10 ; u>=1 ; u-- ) {
    	 System.out.println(u);
     }
     
     //while loop
     System.out.println("______*************_______");
 		int e = 10;
 		while(e>=1) {
 			System.out.println(e);
 			//e--;
 			//--e;
 			e=e-1;
 		}
 		
 		 System.out.println("______*************_______");
  		int d = 10;
  		while(d>=-10) {
  			System.out.println(d);
  			d--;
  			//--e;
  			//e=e-1;
  		}
  		 System.out.println("______*************_______");
  		//do while loop
  		int x =1;
  		do{
  			System.out.println(x);
  			x++;
  		}
  		while(x<=10);
  		
  		 System.out.println("______*************_______");
   		//do while loop
   		int x1 =1;
   		do{
   			System.out.println(x1);
   			x1++;
   		}
   		while(x1>10);	
     
   	 System.out.println("______*************_______");
		//do while loop
		int x2 =1;
		do{
			x2++;
			System.out.println(x2);
			
		}
		while(x2<=10);
		
		 System.out.println("______*************_______");
			//do while loop
			int x3 =1;
			do{
				
				System.out.println(x3);
				x3++;
				if (x3==5) {
					System.out.println("Done Bye!!");
					break;
				}
			}
			while(x3<=10);
	}

}
