package javaInterviewQuestions;

public class PrimeNumber {
	
	
	
	public static boolean isPrimeNumber(int num) {
		if (num<=1) {
		return false;
		}
		for(int i =2;i<num; i++) {
			if(num % i==0) {
			return false;
	}
	
}
return true;
}
	
	public static void getPrimeNumbers(int num) {
		for (int i =2 ; i<=num ; i++ ) {
			if(isPrimeNumber(i)) 
				System.out.print(i +" ");
		}
	}

	public static void main(String[] args) {
		System.out.println("2 is Prime Number : " + isPrimeNumber(2));
		System.out.println("3 is Prime Number : " + isPrimeNumber(3));
		System.out.println("10 is Prime Number : " + isPrimeNumber(10));
		System.out.println("17 is Prime Number : " + isPrimeNumber(17));
		System.out.println("19 is Prime Number : " + isPrimeNumber(19));
       getPrimeNumbers(19);
	}

}
