package org.tnsif.cg.c2tc.collections;

import java.util.*;

public class StackDemo {

	public static void main(String[] args) {
		
	
		
		Stack<String> obj = new Stack<>();
		obj.push("Type A");
		obj.push("Type B");
		obj.push("Object C");
		System.out.println(" Stack :"+obj);
		System.out.println("Peek :"+obj.peek());
		System.out.println("Remove the element :"+obj.pop());
		System.out.println("Remove the element :"+obj.pop());
		System.out.println("Remaining :"+obj);
		System.out.println("Is stack Empty :"+obj.isEmpty());
		
	

			// TODO Auto-generated method stub

	}

}
