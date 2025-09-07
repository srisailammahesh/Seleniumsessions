package javaInterviewQuestions;

public class WhatIsNaNNotANumber {
	/**
	 * what is NaN - Not A Number?
	 * How is NaN defined in different languages?
	 * Java, c , C++ ,Ruby, Python, JavaScript
	 */
	public static void main(String[] args) {
		
         System.out.println(2.0/0.0);
         System.out.println(0.0/0.0);
         //System.out.println(2/0);
         System.out.println(Math.sqrt(-1));
         System.out.println(Float.NaN == Float.NaN);
	}

}
