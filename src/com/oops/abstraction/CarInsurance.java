package com.oops.abstraction;

public class CarInsurance extends Insurance{
	long policyNumber;
	String customerName;
	double premium;
	
	CarInsurance(long policyNumber, String customerName, double premium){
		this.policyNumber=policyNumber;
		this.customerName=customerName;
		this.premium=premium;
	}
	@Override
	double calculatePremium() {
		System.out.println("Car insurance :");
		double totalamount= premium+(premium * 3/100);
		System.out.println("total amount :" + totalamount);
		return totalamount;
	}

	@Override
	void displayPolicydetails() {
		System.out.println("policy number :"+policyNumber);
		System.out.println("customer name :" + customerName);
		System.out.println("premium : " +premium);
	}

}
