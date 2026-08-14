package com.oops.inheritance;

public class PartTimeEmployee extends Employee{
	
	PartTimeEmployee(int id, String name, double salary){
		super(id, name, "PART-TIME",salary);
	}
	
	@Override
	double calculateSalary() {
		return basicSalary + (basicSalary * 5 / 100);
	}

}
