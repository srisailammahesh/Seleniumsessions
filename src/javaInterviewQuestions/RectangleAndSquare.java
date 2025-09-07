package javaInterviewQuestions;


class Overload {
	
	void area (int l , int b) {
		System.out.println("The area of Rectangle is :" + (l*b));
	}
	
	void area (int l ) {
		System.out.println("The area of Square is :" + (l*l));
	}
	
}

public class RectangleAndSquare {
	
	public static void main(String[] args) {
		
      Overload obj = new Overload();
      obj.area(10);
      obj.area(10, 20);
      
      
	}

}
