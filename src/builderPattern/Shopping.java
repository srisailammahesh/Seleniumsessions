package builderPattern;

public class Shopping {
	public int orderID;
	
	public Shopping Login() {
		System.out.println("Default Login");
		return this;
	}
	
	public Shopping login(String un, String pwd) {
		System.out.println(" Login with creds: "+ un + " : " + pwd);
		return this;
	}
	
	public Shopping search() {
		System.out.println("default search with default products...");
		return this;
	}
	
	public Shopping search(String ProductName) {
		System.out.println("search with product Name..." + ProductName);
		return this;
	}
	
	public Shopping search(String ProductName ,int Price) {
		System.out.println("search with product Name..." + ProductName + " and price " + Price);
		return this;
	}
	
	public Shopping addToCart(String ProductName) {
		System.out.println("adding to Cart" + ProductName);
		return this;
	}
	
	public Shopping makePayment(String UPI) {
		System.out.println("making payment via : " + UPI);
		return this;
	}
	
	public Shopping makePayment(String CC, int CVV) {
		System.out.println("making payment via : " + CC + CVV);
		return this;
	}
	
	public Shopping generateOrder() {
		orderID = 12345;
		System.out.println("Your order is " + 12345);
		return this;
	}
	
	public Shopping logout() {
		System.out.println("Logout from Application");
		return this;
	}
	
	public Shopping trackOrder(int orderID) {
		System.out.println("tracking the Order : " + orderID);
		return this;
	}
	

}
