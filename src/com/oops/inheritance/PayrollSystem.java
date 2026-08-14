package com.oops.inheritance;

import java.util.Scanner;

public class PayrollSystem {	
	
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter Employee id :");
		int id=sc.nextInt();
		sc.nextLine();
		
		System.out.println("Enter Employee name :");
		String name=sc.nextLine();
		
		System.out.println("Enter Employee type (FullTime / PartTime / Contract): ");
		String type=sc.nextLine();
		
		System.out.println("Enter Basic Salary :");
		double salary=sc.nextDouble();
		
		Employee emp;
		
		if(type.equalsIgnoreCase("FullTime")) {
			emp=new FullTimeEmployee(id,name,salary);
		} else if(type.equalsIgnoreCase("PartTime")) {
			emp=new PartTimeEmployee(id, name, salary);
		} else {
			emp=new ContractEmployee(id,name,salary);
		} 
		
		emp.display();
	}
}
