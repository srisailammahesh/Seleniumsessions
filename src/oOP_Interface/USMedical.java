package oOP_Interface;

public interface USMedical extends WHO{
	
	/**
	 * interface methods can not have any method body --Abstract method
	 * method declaration - method prototype
	 * no business logic in interface methods
	 * can not create the object  of interface
	 * abstract method  -- no method body -- abstraction -- hiding the implementation
	 * 
	 */
	
	//100% abstraction
	
	//interface variables : by defult  static & final
	int MIN_FEE = 100;
	
	public void cardioservices();
	public void orthoservices();
	public void phisyoservices();
	public void emergencyservices();
	
	//After JDK 1.8 -- 2 major changes
	//1.we can have a static method with method body: This is the abstract method
	//can not override
	public static void printBilling() {
		System.out.println("USMedical--billing");
	}
	
	//2.we can have default method with method body: non static method
	//default keyword is only for interface
	//can be overridden
	default void medicalRecordings() {
		System.out.println("Us--Medical Records");
	}
	
	
	

}
