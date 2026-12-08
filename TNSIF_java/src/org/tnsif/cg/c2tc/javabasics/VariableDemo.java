package org.tnsif.cg.c2tc.javabasics;

public class VariableDemo {
	
	int price=300;
	
	
	void print(){
		String msg ="Thanks";
		System.out.println("Message");
	}
	
	static String message ="Welcome to cap gemini";

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		VariableDemo obj = new VariableDemo();
		System.out.println(obj.price);
		obj.print();
		System.out.println(message);


	}

}
