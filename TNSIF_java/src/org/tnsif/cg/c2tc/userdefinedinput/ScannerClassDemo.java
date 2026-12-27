package org.tnsif.cg.c2tc.userdefinedinput;
import java.util.Scanner;
import java.util.*;


public class ScannerClassDemo {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		System.out.println("enter your name");
		String name=input.nextLine();
		System.out.println("enter your age");
		int age = input.nextInt();
		System.out.println("Your name is: " + name + " your age is :" + age);
		
		// TODO Auto-generated method stub

	}

}


