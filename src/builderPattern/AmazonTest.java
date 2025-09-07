package builderPattern;

public class AmazonTest {

	public static void main(String[] args) {
		Shopping shop = new Shopping();
		shop.login("Test@gmail.com" , "Test123")
             .search("iphone")
              .addToCart("iphone 16")
               .makePayment("123@upi")
               	 .generateOrder()
               	  .logout();
		shop.trackOrder(shop.orderID);
	}

}
