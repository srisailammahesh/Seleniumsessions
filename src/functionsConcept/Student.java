package functionsConcept;

public class Student {

	public static void main(String[] args) {
      Student s1 = new Student();
      int m1 = s1.getStudentsMarks("Snehal");
      System.out.println(m1);
      
      if (m1>=0) {
    	  System.out.println("Print the Marksheet");
    	  
      }else {
    	  System.out.println("No Need to print the markssheet as Student is not found");
      }

	}
	
	//Acceptance criteria 
	//get the student marks on the basis of student name 
	//logic : negative marking -1
	//return marks (int)
	public int getStudentsMarks(String studentName) {
		System.out.println("Getting Student Marks: " + studentName);
		int marks = -1;
		
		if(studentName.equals("Mahesh")) {
			int score = 45;
			int negativeMarks = -5;
			marks = score + negativeMarks;	
		}
		else if (studentName.equals("Bhavishya")) {
			int score = 95;
			int negativeMarks = -5;
			marks = score + negativeMarks;	
		}
		else if (studentName.equals("Madhulika")) {
			int score = 55;
			int negativeMarks = -5;
			marks = score + negativeMarks;	
		}
		else {
			System.out.println("Student not found.." + studentName);
		}
		
		return marks;
	}

}
