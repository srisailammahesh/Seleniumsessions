package javaSessions;

public class DataTypeConcept {

	public static void main(String[] args) {
		// DataTypes
		//Java is Strict Type rule :
		
		//primitive data type: where memory size is fixed.
		// non primitive data type: object, String, class, interface, array,  collections
		
	//Numeric Type: 
		  //1. Integral Value:
		    //1.a: Integer: byte, short, int, long
		    //1.b: Floating type: float, double
		
	      //2. Character Type:char
		
	//Boolean Type:
		  //boolean:true/False
		
		//1. byte:
		//size: 1byte = 8 bits
		//Range: -128 to 127
		byte b = 10;
		b =20;
		System.out.println(b);
		byte b1 = 50;
		System.out.println(b1);
		//byte b2 = 128;
		byte b3 = 127;
		byte b4 =0;
		byte b5 = -12;
		//byte b6 = -129;
		byte age = 45;
		System.out.println(age);
		
		//2.short :
		//Size: 2 bytes = 2*8 = 16 bits
		//range: -32768 to 32767 : -2^15 to 2^15-1
		short sh = 1000;
		short totalBill = 4500;
		System.out.println(totalBill);
		
		//3. int: 
		//Size: 4 bytes = 4*8 =32 bits
		//range: -2147483648 to -2147483647 : -2^32 to 2^32-1
		int i = 10999999;
		int salary = 100000;
		int amount = 12345;
		System.out.println(salary);
		
		//4.long
		//Size: 8 bytes = 8*8 = 64 bits
		//range: -2^63 to 2^63-1
		
		long t = 234234;
		long distance = 342342342;
		long dist = 12323312332123L;
		System.out.println(dist);
		
		//CC, SSN, Passport,Account number,PAN,MOBILE
		
		
		
		//5.float
		//Size: 4 bytes = 4*8 =32 bits
		//range: after the dot(.) , can take upto 6 to 7 digits
		float f1 =12.33f;
		System.out.println(f1);
		float sal = 4509.45f;
		float temp = 41.2f;
		
		//6: double
		//Size: 8 bytes =8*8 = 64bits
		//range: after the dot(.) , can take upto 15 decimal digits
        double d1 = 1234567890;
		System.out.println(d1);
		System.out.println(12.33f);//4bytes
		System.out.println(12.33);//8bytes
		
		
		//Char : single digit value, written with ''
		//size: 2 bytes = 2*8 = 16 bits , unicode values
		//range:a-z ,A-Z, 0-9 
		char gender = 'm';
		char status = 'P';
		char ch = 'a';
		char ct = '1';
		char cf = '$';
		System.out.println(gender);
		System.out.println(status);
		
		//boolean: 
		//size: 1bit
		boolean flag = true;
		boolean flag1 = false;
		System.out.println(flag);
		
		System.out.println(12); // int : 4 bytes
		System.out.println((byte)12);//1byte
		System.out.println(12.33); // double : 8 bytes
		System.out.println(12.33f); // float : 4 bytes
		
		
		
		
			
			
		
		
		    
		

	}

}
