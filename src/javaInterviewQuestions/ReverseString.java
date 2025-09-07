package javaInterviewQuestions;

public class ReverseString {

	public static void main(String[] args) {
		
	//Reverse String
	//difference between String & StringBuffer
	// do we have reverse function in String?
		
	 String s = "Srisailam";
	 
	 //1. using for Loop
	 int len = s.length();
	 String rev = "";
	 
	 for (int i =len-1; i>=0; i--) {
		 rev = rev+ s.charAt(i);
	 }
      System.out.println(rev);
	 
	 //2. using stringbuffer class
	 
	 StringBuffer sf = new StringBuffer(s);
	 System.out.println(sf.reverse());

	}

}
