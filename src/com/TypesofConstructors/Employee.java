package com.TypesofConstructors;

public class Employee {

	int id;
	String name;
	double salary;
// Instance block is also do the same things as constructor, then why we use constructor..?
//A. When the block want execute based on the requirement and specific not generic like instance.
	
	Employee(){
		System.out.println("no arg constructor called");
		id=101;
		name="guru";
		salary=5000;
	}
	public static void main(String[] args) {
		System.out.println("main method started");
		Employee e=new Employee();
		System.out.println(e.id);
		System.out.println(e.name);
		System.out.println(e.salary);

	}

}
