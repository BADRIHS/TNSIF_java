package org.tnsif.cg.c2tc.oops;



class Patient{
	double consultationfee=500;
	
}      

class InsuracePatient extends Patient{
    double consultationfee=100;
    
    void showFee() {
    	System.out.println("fee with insurance :" + consultationfee);
    	System.out.println("fee with insurance :" + super.consultationfee);
    }
    
}

public class SuperOnVariableDemo {

	public static void main(String[] args) {
		InsuracePatient obj1 = new InsuracePatient();
		obj1.showFee();
		
		// TODO Auto-generated method stub

	}

}
