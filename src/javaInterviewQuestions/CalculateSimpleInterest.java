package javaInterviewQuestions;

import java.util.Scanner;

public class CalculateSimpleInterest {

	public static void main(String[] args) {
		float p,r,t,si;
		Scanner input = new Scanner(System.in);
		System.out.println("Enter Principal, rate & time");
		p= input.nextFloat();
		r= input.nextFloat();
		t= input.nextFloat();
		si = (p*r*t)/100;
		System.out.println("Simple Interest:  " +si);

	}

}
