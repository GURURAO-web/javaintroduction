package com.oops.abstraction;

public class Fulltimeemp extends Employee{
	double basicSalary;
	double bonus;

	public Fulltimeemp(int employeeid, String empname, double basicSalary, double bonus) {
		super(employeeid, empname);
		this.basicSalary=basicSalary;
		this.bonus=bonus;
	}
	
	@Override
	public double calculateSalary() {
		return basicSalary + bonus;
	}
	
	

}
