package abstractionConcept;

public abstract class Bank {

	
	 int amt = 100;
	 final int rate = 10;
	 static int loanrate = 5;
	 
	public abstract void loan (); //abstract Method - no method body
	
	
	//Non abstract Method
	public void credit() {
		System.out.println("Bank -- Credit");
	}
	
	public void debit() {
		System.out.println("Bank -- debit");
	}
	
}
