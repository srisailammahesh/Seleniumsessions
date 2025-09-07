package javaSessions;

import java.util.Arrays;

public class ArrayLiterals {

	public static void main(String[] args) {
		//Array Literals: Static array
		
		int num[] = {10,20,30,40,50};
		//length = 5
		//li= 0
		//Hi- length-1 = 4
		
		System.out.println(num[0]);
		System.out.println(num[4]);
		//System.out.println(num[5]);//AIOB
		
		//new Keyword
		System.out.println("***************************************");
		int i[] = new int [10];
		i[0] = 100;
		i[1] = 200;
		i[2] = 300;
		System.out.println(Arrays.toString(i));
		i[3] = 400;
		i[4] = 500;
		System.out.println(Arrays.toString(i));
		
		
		System.out.println("***************************************");
		double salary[] = {12.33 , 33.44, 56.56};
		System.out.println(salary.length);
		
		System.out.println("***************************************");
		String browser[] = {"Chrome" , "Firefox", "Safari" , "Edge"};
		for(String e : browser) {
			System.out.println(e);
		}
		System.out.println(Arrays.toString(browser));
		System.out.println(browser.length);
		browser[0] = "Chromium";
		System.out.println(Arrays.toString(browser));
		System.out.println("***************************************");
		Object empData[] = {"Mahesh" , 30 ,'M', 20.78 , false};
		System.out.println(empData.length);
		empData[4] = true;
		System.out.println(Arrays.toString(empData));
		empData[0] = "Srisailam";
		System.out.println(Arrays.toString(empData));
		
		
		for (Object e : empData) {
			System.out.println(e);
			
		}
		
		for(int p =0 ; p<empData.length; p++) {
			System.out.println(empData[p]);
			
		}
		
		System.out.println("***************************************");
		
		
		int number[] = {10,20,30,40,50};
		
		for(int k = number.length-1; k>=0 ; k--) {
			System.out.println(number[k]);
		}
		
		System.out.println("***************************************");
		
		int count = number.length-1;
		for(int e : number) {
			System.out.println(number[count]);
			count--;
		}

	}

}
