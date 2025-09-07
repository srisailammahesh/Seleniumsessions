package javaInterviewQuestions;

import java.util.Scanner;

public class AreaAndPerimeterOfASquare {

	public static void main(String[] args) {
		// Area = side * side
		// Perimeter = 4 * side
		
		Scanner scanner = new Scanner(System.in);
		int side = 0;
		int area = 0;
		int perimeter = 0;
		System.out.println("Enter the length of Side of Square:");
		side = scanner.nextInt();
		area = side * side;
		perimeter = 4 * side;
		System.out.println("The Area of the Square is :" +area);
		System.out.println("The Perimeter of the Square is :" +perimeter );
		
		

	}

}
