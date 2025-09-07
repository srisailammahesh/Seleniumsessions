package javaInterviewQuestions;

public class OneTo100WithOutUsingLoop {

	public static void main(String[] args) {
		// Print 1 to 100 with out using Loops
		// Recursive function
		// Java Streams
		printNum(1);
		printNumber(1,100);
	}
	public static void printNum(int num) {
		if(num <= 100) {
			System.out.println(num);
			num++;
			printNum(num);
			
		}
	}

	public static void printNumber(int stnum , int endnum) {
		if(stnum <= endnum ) {
			System.out.println(stnum);
			stnum++;
			printNumber(stnum , endnum);
			
		}
	}
	
	}

	


