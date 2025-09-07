package javaSessions;

public class TwoDimArray {

	public static void main(String[] args) {
		String data [][] = {
				{"Sony" , "Handy" , "camera " ,"InSTock"},
				{"Cannon" , "Still" , "camera " ,"OUTOFSTock"},
				{"Panasonic" , "Handy" , "camera " ,"InSTock"},
				{"Samsung" , "Still" , "camera " ,"OUTOFSTock"},
		};
		
		System.out.println(data.length);
		System.out.println(data[0][0]);
		System.out.println(data[0][1]);
		System.out.println(data[0][2]);
		System.out.println(data[0][3]);
		//System.out.println(data[0][4]); AIOB
		System.out.println(data[3][3]);
		
		for(int i=0 ; i<=data.length-1; i++) {
			for(int j =0 ;j<=data.length-1; j++) {
				System.out.print(data[i][j]+ " ");
			}
			System.out.println();
		}
	}

}
