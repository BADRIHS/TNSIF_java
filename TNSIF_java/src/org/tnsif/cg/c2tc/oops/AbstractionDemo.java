package org.tnsif.cg.c2tc.oops;


abstract class Atm{
	void welcomeMessage() {
	  System.out.println("Scam me");
	  }
	
	abstract void insertCard(); //abstract
	abstract void enterPin();
	abstract void withDraw();
	abstract void checkBalance();
	}


class Bob extends Atm{

	@Override
	void insertCard() {
		// TODO Auto-generated method stub
		System.out.println("Card inserted successfully");
		
	}

	@Override
	void enterPin() {
		// TODO Auto-generated method stub
		System.out.println("Pin entered sucessfully");
		
	}

	@Override
	void withDraw() {
		
		System.out.println("Enter ythe amount to withdraw");
		System.out.println("Please collect the cash");
		
		// TODO Auto-generated method stub
		
	}

	@Override
	void checkBalance() {
		// TODO Auto-generated method stub
		System.out.println("Your balance is displayed");
		
	}	
}



public class AbstractionDemo {

	public static void main(String[] args) {
		Atm bob =new Bob();
		bob.insertCard();
		bob.enterPin();
		bob.withDraw();
		bob.checkBalance();
		bob.welcomeMessage();
		
		
	
		// TODO Auto-generated method stub

	}

}
