package oOP_Interface;

public class TestHospital {

	public static void main(String[] args) {
		FortisHospitals fh = new FortisHospitals();
		fh.cardioservices();
		fh.emergencyservices();
		fh.eNTservices();
		fh.eyeservices();
		fh.handservices();
		fh.legservices();
		fh.medicalTraining();
		fh.optTraining();
		fh.orthoservices();
		fh.phisyoservices();
		fh.skinservices();
		fh.stomachservices();
		
		
		fh.medicalRnD();
		Medical.medicalNews();
		fh.covidVaccination();
		
		System.out.println(USMedical.MIN_FEE);
		System.out.println(FortisHospitals.MIN_FEE);
		USMedical.printBilling();//static method will be called using interface name
		FortisHospitals.printBilling();
		
		fh.medicalRecordings();// default method from parent interface
		
		
		System.out.println(" ***************************************************************");
		
		//child class object can be referred by  parent interface ref variable
		//TOP Casting
		USMedical us = new FortisHospitals();
		us.emergencyservices(); //USMedical
		us.orthoservices(); //USMedical
		us.phisyoservices(); //USMedical
		us.cardioservices(); //USMedical
		
		us.covidVaccination();//WHO
		System.out.println(" ***************************************************************");
		
		//interface  to interface method access
		//using interface to interface casting
		//us--->UK
		UKMedical ukm = (UKMedical) us ;
		ukm.emergencyservices();
		ukm.eNTservices();
		ukm.eyeservices();
		ukm.skinservices();
		
		System.out.println(" ***************************************************************");
		
		INDMedical indm = (INDMedical) us ;
		indm.emergencyservices();
		indm.handservices();
		indm.legservices();
		indm.stomachservices();
		
		
		System.out.println(" ***************************************************************");
		
		
		UKMedical uk = new FortisHospitals();
		uk.emergencyservices();
		uk.eNTservices();
		uk.skinservices();
		uk.skinservices();
		
		uk.covidVaccination();//

		
		System.out.println(" ***************************************************************");
		
		
		INDMedical ind = new FortisHospitals();
		ind.emergencyservices();
		ind.handservices();
		ind.legservices();
		ind.stomachservices();
		
		ind.covidVaccination();//WHO

	}

}
