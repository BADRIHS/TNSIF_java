package org.tnsif.cg.c2tc.finalkeyworddemonstration;


final class AadhaarCard{
	String name="Badri";
	long aadhaar = 43255256262l;
	void name(final int no) {
		System.out.println(no+" "+name+" card no :"+aadhaar);
	}
}

//class AadhaarCard extends C1{
//	
//}

public class FinalOnClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		AadhaarCard c1 =new AadhaarCard();
		c1.name(1);
		

	}

}
