package com.oops.abstraction;

public class Regularcust extends Customer{

	@Override
	double calculatediscount(double amount) {
		System.out.println("regular customer:");
		double discount =amount *5 /100;
		System.out.println("dicount : " + discount);
		double total=amount - discount;
		System.out.println("final amount :"+total);
		return 0;
	}
	
}
