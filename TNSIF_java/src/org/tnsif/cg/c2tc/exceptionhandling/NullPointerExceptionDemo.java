package org.tnsif.cg.c2tc.exceptionhandling;

public class NullPointerExceptionDemo {

	public static void main(String[] args) {
		
		try {
		String str =null;
		System.out.println(str.length());
		}catch(Exception e) {
			System.out.println(e);
		}
		
		System.out.println("welcome");
		
		
		
		// TODO Auto-generated method stub

	}

}
