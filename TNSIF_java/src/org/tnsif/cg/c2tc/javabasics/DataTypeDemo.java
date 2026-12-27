package org.tnsif.cg.c2tc.javabasics;

import java.util.Arrays;

public class DataTypeDemo {

	public static void main(String[] args) {
		int orderId=101;
		double price=299.99;
		boolean isDelivered =false;
		char rating='A';
		float Deliverydistance =5.3f;
		long deliveryBoyMobile =9845231L;
		byte deliverTime=45;
		short restaruntID=12;
		// TODO Auto-generated method stub

		String CustomerName="surya";
		String [] foodItems= {"burger","fries","coke"};
		 
		
		
		System.out.println("Customer summary");
		System.out.println("CustomerName: "+ CustomerName);
		System.out.println("orderId: "+orderId);
		System.out.println("restaruntID :"+restaruntID);
		System.out.println(" delivery boy contact number :"+deliveryBoyMobile);
		System.out.println("Item oredered :" + Arrays.toString(foodItems));
		
 	}

}
