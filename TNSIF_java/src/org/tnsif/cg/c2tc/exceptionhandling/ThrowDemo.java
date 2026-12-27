package org.tnsif.cg.c2tc.exceptionhandling;

public class ThrowDemo {

	public static void main(String[] args) {
		
		int age = 12;
		
		
		if(age<18)
		{
			throw new ArithmeticException("  NO ENTRY ");
		}else {
			System.out.println("YOU CAN ENTER");
			
		}
		// TODO Auto-generated method stub

	}

}
