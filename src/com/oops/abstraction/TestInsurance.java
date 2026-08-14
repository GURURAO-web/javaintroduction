package com.oops.abstraction;

import java.util.Scanner;

public class TestInsurance {

	public static void main(String[] args) {
//		Scanner sc=new Scanner(System.in);
//		System.out.println("policy number :");
//		long policyNumber=sc.nextLong();
//		System.out.println("customer name:");
//		String customerName=sc.next();
//		System.out.println("premium amount");
//		double premium=sc.nextDouble();
//		System.out.println("age :");
//		int age=sc.nextInt();
//		System.out.println("amount :");
//		double amount=sc.nextDouble();
		
		Insurance i;
		i=new HealthInsurance(678990,"mani",100000.0);
		i.displayPolicydetails();
		System.out.println("----------------------");
		i=new CarInsurance(1234,"krishna",500000.0);
		i.displayPolicydetails();
		System.out.println("----------------------");
		i=new LifeInsurance(5432,"abhi",4000000.0,45);
		i.displayPolicydetails();
	}

}
