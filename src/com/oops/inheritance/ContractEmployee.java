package com.oops.inheritance;

public class ContractEmployee extends Employee{

	ContractEmployee(int id, String name,double salary){
		super(id, name,"CONTRACT",salary);
	}
	
	@Override
	double calculateSalary() {
		return basicSalary;
	}
}
