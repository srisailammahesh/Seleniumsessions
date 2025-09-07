package javaSessions;

//
//
//byte - This is an 8-bit signed integer.
//
//short - This is a 16-bit signed integer.
//
//int - This is a 32-bit signed integer.
//
//long - This is a 64-bit signed integer.
//
//float - This is a 32-bit  floating point.
//
//double - This is a 64-bit floating point.

public class TypeCastig {

	public static void main(String[] args) {
  //-128 to 127
    byte b1 = 10;
    byte b2 = 20;
    
    //byte b3 = b1/b2;
    //short b3 = b1/b2;
    int b3 = b1/b2;
    System.out.println(b3);
    long b4 = b1/b2;
    System.out.println(b4);
    
    //-32768 to 32767
    short s1 = 1000;
    short s2 = 2000;
//    short s3 = s1+s2;
//    System.out.println(s3);
//    byte s5 = s1+s2;
//    System.out.println(s5);
    int s4 = s1+s2;
    System.out.println(s4);
    long s6 = s1+s2;
    System.out.println(s6);
    
    byte  t = 10;
    short s = t;
    System.out.println(s);
    
    int i = t;
    System.out.println(i);
    
    int p = 250;
//    byte m = p;
    byte m = (byte) p;
System.out.println(m);

short k = 200;
byte n = (byte)k;
System.out.println(n);

	short h = 25;
	int j = h;
	System.out.println(j);
    
	int a = 127;
	byte d = (byte) a;
	System.out.println(a);
	
	
	int total = -20;
	byte bill = (byte)total;
	System.out.println(bill);
	System.out.println("---------");
	//-128 to 127
	byte price = 100;
	short p1 =price;
	int p2 =price;
	long p3 =price;
	float p4 =price;
	double p5 =price;
	
	System.out.println(price);
	System.out.println(p1);
	System.out.println(p2);
	System.out.println(p3);
	System.out.println(p4);
	System.out.println(p5);
	
	System.out.println("---------");
	
	double bmi = 200.33;
	float bmf = (float) bmi;
	System.out.println(bmf);
	
	long bml = (long) bmi;
	System.out.println(bml);
	
	int bmI = (int) bmi;
	System.out.println(bmI);
	
	short bmS = (short) bmi;
	System.out.println(bmS);
	
	byte bmB = (byte) bmi;
	System.out.println(bmB);
	
	System.out.println("---------");
	
	long num = 1200;
	float nf = num;
	System.out.println(nf);
	
	int ni = (int) nf ;
	System.out.println(ni);
	
	short ns = (short) nf;
	System.out.println(ns);
	
	byte nb = (byte) nf;
	System.out.println(nb);
	
	System.out.println("---------");
	
	char ch = 'a';
	byte ci = (byte) ch;
	System.out.println(ci);
	
	short cs = (short) ch;
	System.out.println(cs);
	
	int cI = ch;
	System.out.println(cI);
	
	long cl = ch;
	System.out.println(cl);
	
	float cf = ch;
	System.out.println(cf);
	
	double cd = ch;
	System.out.println(cd);
	
	System.out.println("---------");
	
	char th = 'A';
	byte tb = (byte) th;
	System.out.println(tb);
	
	long test = 98;
	char ce = (char) test;
	System.out.println(ce);
	
	float pr = 99.3f;
	char cp = (char) pr;
	System.out.println(cp);
	
	byte number = 065;
	System.out.println(number);
	}

}
