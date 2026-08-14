package com.oops.inheritance;

import java.util.Scanner;

public class Employee {
	
	int empId;
	String empName;
	String empType;
	double basicSalary;
	
	Employee(int empId,String empName,String empType,double basicSalary){
		this.empId=empId;
		this.empName=empName;
		this.empType=empType;
		this.basicSalary=basicSalary;
	}
	
	double calculateSalary() {
		return basicSalary;
	}
	
	void display() {
		System.out.println("\nEmployee Details");
		System.out.println("----------------------");
		System.out.println("Employee id : " + empId);
		System.out.println("Employee name : " + empName);
		System.out.println("Employee type : " + empType);
		System.out.println("Basic Salary : " + basicSalary);
		System.out.println("Net Salary : " + calculateSalary());
	}
}