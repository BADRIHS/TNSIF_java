package org.tnsif.cg.c2tc.oops;

class Patient1{
	String PatientID="P01";
	String name = "suresh";
	
void showBill() {
	System.out.println("Patient ID: "+PatientID);
	System.out.println("Patient name : "+name);
}
}

class InsuranceC extends Patient1{
	String insuranceC ="star health"; 

void showBill() {
	super.showBill();
	System.out.println("super keyword used");
System.out.println("Insurance patient: "+insuranceC);
	
	
}
}





public class SuperOnMethodDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		InsuranceC pa1 =new InsuranceC();
		pa1.showBill();
		

	}

}
