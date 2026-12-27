package org.tnsif.cg.c2tc.oops;



class Employee1{
	private String name;
	private int employeeid;
	private double salary;
	
	
	public String getName() {
		return name;
	}
	
	
	public void setName(String name) {
		this.name = name;
	}
	
	
	public int getEmployeeid() {
		return employeeid;
	}
	
	
	public void setEmployeeid(int employeeid) {
		this.employeeid = employeeid;
	}
	
	
	public double getSalary() {
		return salary;
	}
	
	
	public void setSalary(double salary) {
		this.salary = salary;
	}
	
	Employee1(){
		this.name="badri";
		this.salary=12000;
		this.employeeid=01;
	}
	
	
}


public class UsingEncapsulation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Employee1 emp1 = new Employee1();
		
//		emp1.setName("ram");
//		emp1.setEmployeeid(120);
//		emp1.setSalary(2000);
//		
		System.out.println(emp1.getName());
		System.out.println(emp1.getEmployeeid());
		System.out.println(emp1.getSalary());
		
	 	
		
		
		

	}

}
