package javaInterviewQuestions;

public class SwapWithOutThirdVar {

	public static void main(String[] args) {
		
		int x = 5;
		int y = 10;
		
		//x= 10 , y =5
		//1 Using Third Variable : t
		
//		int t ;
//		t = x;
//		x = y;
//		y = t;
		
		//2 without using third Variable : using + operator
		
//		x = x+y; //5+10 = 15
//		y = x-y; //10-10 = 5
//		x = x-y; //15-5 = 10
		
		//3 without using third Variable : using * operator
		
//		x = x * y; //5*10 = 50
//		y = x / y; // 50/10 = 5
//		x = x / y; // 50/5 = 10
		
		
		//4 using XOR:^
		
		// int x = 5; 0101
		// int y = 10; 1010
		
		x = x ^ y; //15 -> 1111
		y = x ^ y; //10 -> 1010
		x = x ^ y; //5 -> 0101
		
		
		System.out.println(x);
		System.out.println(y);

	}

}
