package com.oops.abstraction;

public abstract class Employee {
	
	int employeeid;
	String empname;
	
	public Employee(int employeeid, String empname) {
		this.employeeid=employeeid;
		this.empname=empname;
	}
	
	public abstract double calculateSalary();
	
	public void display() {
		System.out.println("empid : " + employeeid);
		System.out.println("empname :" + empname);
	}
}
