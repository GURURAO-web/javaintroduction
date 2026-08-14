package com.oops.inheritance;

public class FullTimeEmployee extends Employee{
	
	FullTimeEmployee(int id, String name, double salary){
		super(id, name,"FULL-TIME",salary);
	}
	
	@Override
	double calculateSalary() {
		return basicSalary + (basicSalary * 20 /100) + (basicSalary * 10 /100);
	}
	
}
