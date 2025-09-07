package functionsConcept;

public class User {
	
	public int getUserBillAmount(String userName) {
		System.out.println("Getting bill Amount for "+ userName);
		int amount = -1;
		if (userName.equals("Mahesh")) {
			amount = 1000;
		}
		else if (userName.equals("Madhulika")) {
			amount = 2000;
		}
		else if (userName.equals("Bhavishya")) {
			amount = 500;
		}
		else {
			System.out.println("User not found " + userName);
			//return -1;
		}	
		
		return amount;
	}

	public static void main(String[] args) {
		
     User u1 = new User();
     int num = u1.getUserBillAmount("Ujwala");
     System.out.println(num);
     
     if(num<0) {
    	 System.out.println("no need to generate the Invoice");
     }
     else {
    	 System.out.println("Send the Invoice");
     }
	}

}
