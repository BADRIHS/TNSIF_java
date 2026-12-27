package org.tnsif.cg.c2tc.userdefinedinput;
import java.util.*;

public class ScannerCharDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner in = new Scanner(System.in);
		System.out.println("Enter your char");
		String name = in.next();
		System.out.println(name);
		char ch = name.charAt(0);
		System.out.println(ch);
		in.close();
		

	}

}
