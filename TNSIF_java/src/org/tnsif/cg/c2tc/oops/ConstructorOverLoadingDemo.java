package org.tnsif.cg.c2tc.oops;


class Employ{
	int employeeId;
	String EmployeeName;
	String department;
	double salary;
	
	
	Employ(){
		
	}	



Employ(int employeeId,String EmployeeName,String department,double salary){
	this.employeeId=employeeId;
	this.EmployeeName=EmployeeName;
	this.department=department;
	this.salary=salary;
	
	}	

Employ(String EmployeeName,String department,double salary){
	
	this.EmployeeName=EmployeeName;
	this.department=department;
	this.salary=salary;
	
}

Employ(String department,double salary){
	
	
	this.salary=salary;
	this.department=department;
}


Employ(Employ other){
	this.employeeId=other.employeeId;
	this.EmployeeName=other.EmployeeName;
	this.salary=other.salary;
	this.department=other.department;
}



void displayDetails()
{
	System.out.println("EmployeeID: "+employeeId);
	System.out.println("Employee Name: "+EmployeeName);
	System.out.println("Department: "+department);
	System.out.println("Salary: "+salary);
	System.out.println("--------");
}


}


public class ConstructorOverLoadingDemo {

	public static void main(String[] args) {

		Employ em0=new Employ();
		
		Employ em1=new Employ(101,"Lokesh","Sales",300000);
		
		Employ em4=new Employ(101,"Lokesh","Sales",300000);
		
		Employ em2=new Employ("tech",600000);
		
		Employ em3=new Employ("ram","Sushma",20000);
		
		em1.displayDetails();
		em2.displayDetails();
		em3.displayDetails();
		em0.displayDetails();
		em4.displayDetails();


	}

}
