package org.tnsif.cg.c2tc.oops;


class Patient2 {
	String PatientId;
	String name;
	
	
	Patient2(){
		PatientId="P01";
		name="ram";
			
	}


Patient2(String PatientID,String name){
	this.PatientId =PatientID;
	this.name=name;
	}
}

class InsurnaceC extends Patient2{
	
	String CompanyN;

	public InsurnaceC(String PatientID, String name,String CompanyN ) {
		super(PatientID, name);
		this.CompanyN=CompanyN;
		this.PatientId="p02";
		this.name="bala";
		
			// TODO Auto-generated constructor stub
	}
	void CompanyDetails(){
		System.out.println("PatientID :"+PatientId);
		System.out.println("name:"+name);
		System.out.println("CompanyN:"+CompanyN);
	}
		
}


public class SuperOnConstructor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//	Patient2 pa1 = new Patient2();
		InsurnaceC pa2 = new InsurnaceC("p03","sam","america healthstar");
		pa2.CompanyDetails();
	}

}
