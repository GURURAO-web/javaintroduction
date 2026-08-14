package com.oops.abstraction;

public class Parttime extends Employee{
	int hourwork;
	int hourrate;

	public Parttime(int employeeid, String empname,int hourwork, int hourrate) {
		super(employeeid, empname);
		this.hourrate=hourrate;
		this.hourwork=hourwork;
	}

	@Override
	public double calculateSalary() {
		return hourwork * hourrate ;
	}

	
}
