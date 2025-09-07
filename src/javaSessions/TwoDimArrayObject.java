package javaSessions;

public class TwoDimArrayObject {

	public static void main(String[] args) {
		Object empdata [][] = {
				{"Mahesh" , 45 , 'M', true},
				{"Srisailam" , 45 , 'M' ,false},
				{"Bhavishya" , 9 , 'F' ,true},
				{"Srisailam Mahesh" , 45 , 'M' ,true},
		};
		
		System.out.println(empdata.length);
		
		
		for(int i=0 ; i<=empdata.length-1; i++) {
			for(int j =0 ;j<=empdata.length-1; j++) {
				System.out.print(empdata[i][j]+ " ");
			}
			System.out.println();
		}

	}

}
