package javaSessions;

public class CharConcept {

	public static void main(String[] args) {
		
		//ASCII : charters : value : universal
		// a-z : 97 to 122
		// A-Z : 65 to 90
		// 0-9 : 48 to 57
		char ch = 'a';
		char bh = 'b';
		System.out.println(ch+bh);
		System.out.println(ch);
		System.out.println(bh);
		System.out.println(ch-bh);
		System.out.println(ch/2);
		System.out.println('a'+'A');
		System.out.println('$'+'a');
		System.out.println(' '+1);
		System.out.println("Hello"+"World"+ch+bh);
		System.out.println("Hello"+"World"+(ch+bh));
		
		char th = 'g';
		System.out.println(th+0);
		
		char yh = 'a';
		System.out.println((byte)yh);
//		System.out.println((short)yh);
//		System.out.println((int)yh);
//		System.out.println((long)yh);
		
		char rh = 'a';
		char ph = 'b';
		int er = 100;
		
		System.out.println(rh+ph+er);
		System.out.println((char)97);
		System.out.println((char)45);
		System.out.println((char)16009991);
		System.out.println((char)32);
		System.out.println((char)97 +(char)98);
		System.out.println((char)97 + " " + (char)98);
		System.out.println('a' +""+'b');
		
		System.out.println((char)0);
		
		int k = 'a';
		System.out.println(k);
		System.out.println((char)k);
		
		float f1 = 100f;
		System.out.println(f1);
		float f2 = 'a';
		System.out.println(f2);
		
		

	}

}
