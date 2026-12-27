package org.tnsif.cg.c2tc.oops;


class Person{
	
	private String name;
	private int age;
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}

	
	void Displaydetails(){
		System.out.println("name:"+name);
		System.out.println("age:"+ age);
		
	}
}



public class ThisDemo {

	public static void main(String[] args) {
		Person p1 = new Person();
		Person p2 = new Person();
		p1.setName("Tejas");
		p1.setAge(27);
		
		
		p2.setName("Mamatha");
		p2.setAge(23);
		
//		p1.name="ram";
		
		
		System.out.println("First Person Details");
		p1.Displaydetails();
		
		System.out.println("Second Person Details");
		p2.Displaydetails();
		
//		System.out.println(""+name);
	

		// TODO Auto-generated method stub

	}

}
