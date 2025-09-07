package javaInterviewQuestions;

import java.util.Scanner;

public class AreaOfACircle {
 //Area = pi * radius * radius
	public static void main(String[] args) {
		Scanner scanner = new Scanner (System.in) ;
		
		System.out.println("Plase Enter the Radius: ");
		double radius = scanner.nextDouble();
		
		System.out.println("Area of the Circle is: " + Math.PI * Math.pow(radius, 2) );
			
		scanner.close();

	}

}
