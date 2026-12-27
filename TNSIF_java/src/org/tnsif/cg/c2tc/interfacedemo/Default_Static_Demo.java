package org.tnsif.cg.c2tc.interfacedemo;

interface Vehicle{
	void start();
	void stop();
//	final static 
	int Max_speed=120;
	
	public default void repair()
	{
		System.out.println("We provide repair service");
	}
	static void checkMaintaince()
	{
		System.out.println("Vehicle maintaince taken care here");
	}
}

class Car implements Vehicle
{
	private String model;
	
	Car(String model)
	{
		this.model=model;
	}

	@Override
	public void start() {
		System.out.println("Car " +model+" starting" );
		
	}

	@Override
	public void stop() {
		System.out.println("Car " +model+" stopping" );
	}
	
}

class Bike implements Vehicle
{

	private String type;
	
	Bike(String type)
	{
		this.type=type;
	}
	@Override
	public void start() {
		System.out.println("Bike " +type+" starting" );
		
	}

	@Override
	public void stop() {
		System.out.println("Bike " +type+" stopping" );
	}
	
}

public class Default_Static_Demo {

	public static void main(String[] args) {
		Vehicle car=new Car("KIA");
		Vehicle bike=new Bike("RX 100");
		
		car.start();
		car.stop();
		
		System.out.println("-------------");
		
		bike.start();
		bike.stop();
		
		System.out.println("-------------");
		
	    car.repair();
	    bike.repair();
	    
	    System.out.println("-------------");
	    
	    Vehicle.checkMaintaince();
	    
	    System.out.println("-------------");
	    
	   
	    System.out.println("MaxSpeed "+Vehicle.Max_speed);

	}

}