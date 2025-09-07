package oOP_Interface;

public class FortisHospitals extends Medical implements USMedical , UKMedical , INDMedical{

	
	static int MIN_FEE = 100;
	
	@Override
	public void cardioservices() {
		System.out.println("FH-- cardioservices");
		
	}

	@Override
	public void orthoservices() {
		System.out.println("FH-- orthoservices");
		
	}

	@Override
	public void phisyoservices() {
		System.out.println("FH-- phisyoservices");
		
	}

	@Override
	public void eyeservices() {
		System.out.println("FH-- eyeservices");
		
	}

	@Override
	public void eNTservices() {
		System.out.println("FH-- eNTservices");
		
	}

	@Override
	public void skinservices() {
		System.out.println("FH-- skinservices");
		
	}

	@Override
	public void legservices() {
		System.out.println("FH-- legservices");
		
	}

	@Override
	public void handservices() {
		System.out.println("FH-- handservices");
		
	}

	@Override
	public void stomachservices() {
		System.out.println("FH-- stomachservices");
		
	}

	
	public void medicalTraining() {
		System.out.println("FT--medicalTraining");
	}
	
	public void optTraining() {
		System.out.println("FT--optTraining");
	}

	@Override //Common method
	public void emergencyservices() {
		System.out.println("FT--emergencyservices");
		
	}
	
	@Override
	public void medicalRnD() {
		System.out.println("FH -- RND");
	}

	@Override //WHO 
	public void covidVaccination() {
		System.out.println("FH -- covidVaccination");
	}
	
	public static void printBilling() {
		System.out.println("FH--billing");
	}
	
	//default method can be overridden in the child class with public
	@Override
	public void medicalRecordings() {
		System.out.println("FH--Medical Records");
	}
}
