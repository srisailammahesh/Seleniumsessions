package methodCalling;

public class Testing {
	

	public static void t1(Testing p1) {
		System.out.println("t1 Method");
		Testing.t2(p1);
	}
	public static void t2(Testing ob) {
		System.out.println("t2 Method");
		ob.m3();
	}
	public static void t3() {
		System.out.println("t3 Method");
	}
	
	public void m1(Testing g1) {
		System.out.println("M1 Method");
		Testing.t1(g1);
	}
	
    public void m2() {
    	System.out.println("M2 Method");
    	
	}

   public void m3() {
	   System.out.println("M3 Method");
	
   }

	public static void main(String[] args) {
		Testing obj = new Testing();
		obj.m1(obj);//Call By reference

	}

}
