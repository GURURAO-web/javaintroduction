package com.oops.abstraction;

import java.util.Scanner;

public class TestCustomer {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter amount :");
		double amount=sc.nextDouble();
		
		Customer c;
		c=new Regularcust();
		c.calculatediscount(amount);
		System.out.println("--------------");
		
		c=new VIPcust();
		c.calculatediscount(amount);
	}

}
