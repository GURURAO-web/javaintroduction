package com.oops.abstraction;

public class HealthInsurance extends Insurance{
	
	long policyNumber;
	String customerName;
	double premium;
	
	HealthInsurance(long policyNumber,String customerName,double premium){
		this.policyNumber=policyNumber;
		this.customerName=customerName;
		this.premium=premium;
	}
	
	@Override
	double calculatePremium() {
		System.out.println("health insurance:");
		double totalamount=premium + (premium * 10/100);
		System.out.println("total amount :" +totalamount);
		return totalamount;
	}

	@Override
	void displayPolicydetails() {
		System.out.println("policy number :"+policyNumber);
		System.out.println("customer name :" + customerName);
		System.out.println("premium : " +premium);
		
	}

}
