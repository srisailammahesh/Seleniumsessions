package javaInterviewQuestions;

import java.util.Scanner;

public class SimpleInterest {

	public static void main(String[] args) {
		Scanner userInput = new Scanner(System.in);
		
		double principal ;
		double rate;
		double time;
		double result;
		
		System.out.println("Enter The Principal Amount:");
		principal = userInput.nextDouble();
		System.out.println("Enter The Rate Amount:");
		rate = userInput.nextDouble();
		System.out.println("Enter The Time:");
		time = userInput.nextDouble();
		result = principal*rate*time /100;
		System.out.println(result);
		

	}

}
