package org.tnsif.cg.c2tc.exceptionhandling;

public class TwoCatchBlock {

	public static void main(String[] args) {
		
		
		int number[]=new int[4];
		  try {
			  number[9]=50/0;
//			  number[9]=50/5;
			}catch(ArithmeticException e)
			{
				System.out.println("Zero caught Exception");
//				System.out.println(e.getMessage());
				System.out.println(e);
			}catch(ArrayIndexOutOfBoundsException e)
			{
				System.out.println("Array caught Exception");
				System.out.println(e);
			}		
			
		}

		// TODO Auto-generated method stub
	}



