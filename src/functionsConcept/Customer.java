package functionsConcept;

import java.util.ArrayList;

public class Customer {
	
	public ArrayList<String> getProductList(String name) {
		System.out.println("Getting the Product List for customer: " + name);
		
		ArrayList<String> productList = new ArrayList<String>();//pc=0; size=0;
		if (name.equals("Bhavishya")) {
			productList.add("imac");
			productList.add("MacBook Pro");
			productList.add("ipad");
		}
		
		else if (name.equals("Mahesh")) {
			productList.add("Samsung Galaxy");
			productList.add("Samsung Tablet");
			
		}
		else if (name.equals("Srisailam")) {
			productList.add("Airtel SIM");
			
			
		}
		else {
			System.out.println("Customer Not Found");
		}
		return productList;
	}
	
	

	public static void main(String[] args) {
		Customer c1= new Customer(); 
			
		ArrayList<String>	prList = c1.getProductList("Bhavishya");
	System.out.println(prList);
    System.out.println(prList.size());
	}

}
