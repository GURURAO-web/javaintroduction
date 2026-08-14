package com.oops.abstraction;

public class VIPcust extends Customer{

	@Override
	double calculatediscount(double amount) {
		System.out.println("vip customer:");
		double result=amount * 25/100;
		System.out.println("discount " + result);
		double total=amount - result; 
		System.out.println("final amount : "+ total);
		return total;
	}

}
