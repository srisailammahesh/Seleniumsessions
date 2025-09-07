package javaSessions;

import java.util.ArrayList;

public class ArrayListConcept {

	public static void main(String[] args) {
		
		ArrayList ar = new ArrayList();
		ar.add(100);//0
		ar.add(200);//1
		System.out.println(ar.size());
		ar.add(12.33);//2
		ar.add("Mahesh");//3
		ar.add('A');//4
		System.out.println(ar.size());
		ar.add(12.23f);//5
		System.out.println(ar.size());
		ar.remove(5);
		System.out.println(ar.size());
		System.out.println(ar);
		System.out.println(ar.get(1));
		System.out.println(ar.getFirst());
		System.out.println(ar.getLast());
		System.out.println(ar.getClass());
		
		for(int i = 0; i<ar.size(); i++) {
			System.out.println(ar.get(i));
		}
		
		//Arraylist with Generics: <Data Type>

		ArrayList<Integer> marklist = new ArrayList<Integer>();
		
		
		marklist.add(100);
		marklist.add(20);
		//marklist.add(12.33);
		
		ArrayList<Byte> blist = new ArrayList<Byte>();
		blist.add((byte) 9);
		ArrayList<Short> slist = new ArrayList<Short>();
		slist.add((short) 10);
		ArrayList<Double> dlist = new ArrayList<Double>();
		dlist.add(12.33);
		ArrayList<String> stlist = new ArrayList<String>();
		stlist.add("Mahesh");
		stlist.add("Srisailam");
		stlist.add("Bhavishya");
		System.out.println(stlist.size());
		System.out.println(stlist);
		
		for(String e : stlist){
			System.out.println(e);
			
		}
		
		ArrayList<Object> olist = new ArrayList<Object>();
		
		olist.add("Mahesh");
		olist.add('M');
		olist.add(12.33);
		olist.add(123);
		olist.add(true);
		
		System.out.println(olist);
		System.out.println(olist.size());
		
		for(Object e : olist){
			System.out.println(e);
			
		}
	}

}
