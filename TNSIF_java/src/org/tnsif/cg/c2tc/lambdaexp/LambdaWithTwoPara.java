package org.tnsif.cg.c2tc.lambdaexp;

@FunctionalInterface
interface Bonus2
{
	double calculate(double salary,double bonus);
}

public class LambdaWithTwoPara {

	public static void main(String[] args) {
		Bonus2 employee=(salary,bonus)-> salary+(salary*bonus/100);
			
		 //lambda expression with two variables
		
		
		double result=employee.calculate(40000,30000);
		
		System.out.println("Bonus :"+result);

	}

}