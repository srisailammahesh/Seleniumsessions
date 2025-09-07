package functionsConcept;

public class MethodConcept {
	//can create function inside the function
	//No concept of Nested function
	//functions are parallel to Each Other
	
	public void test(){
		
	}
	
    public void name(){
		
	}

    public int calculateSalary(int baseSalary , int bonus, int tax ,boolean isApplicable, int performanceBonus){
	    int finalSalary = baseSalary+bonus-tax;
	    
	    if(isApplicable) {
	    	finalSalary = finalSalary+performanceBonus;
	    }
	    return finalSalary;
    	
    	
    }

	public static void main(String[] args) {
		MethodConcept obj = new MethodConcept();
		//Mahesh
		int salary = obj.calculateSalary(1000, 500, 5, true,1000);
		System.out.println(salary);
        //Srisailam
		salary = obj.calculateSalary(1000, 500, 5, false,0);
		System.out.println(salary);
	}

}
