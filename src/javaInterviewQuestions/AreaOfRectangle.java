package javaInterviewQuestions;

import java.util.Scanner;

public class AreaOfRectangle {
    //Area = l & b
	public static void main(String[] args) {
		
    double l = 34.2, b =46.8, area;
    
    area= l * b;
    System.out.println("Area of Rectangle is " + area);
    
    
    //
	int l1 , b1 , Area;
	System.out.println("Enter Values of Sides:");
	Scanner r = new Scanner(System.in);
	l1=r.nextInt();
	b1=r.nextInt();
	Area=l1*b1;
	System.out.println("Area of Rectangle " + Area);
	}
	
	
    

}
