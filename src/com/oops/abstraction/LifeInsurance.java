package com.oops.abstraction;

public class LifeInsurance extends Insurance{

		long policyNumber;
		String customerName;
		double premium;
		int age;
		double totalamount=0;
		
		LifeInsurance(long policyNumber, String customerName, double premium,int age){
			this.policyNumber=policyNumber;
			this.customerName=customerName;
			this.premium=premium;
			this.age=age;
		}

		@Override
		double calculatePremium() {
			System.out.println("life insruance :");
			if(age<30) {
				 totalamount =premium + (premium * 10/100);
			} else if(age >= 30  && age <= 50) {
				 totalamount = premium+(premium * 20/100);
			} else {
				 totalamount =premium+(premium * 60/100);
			}
		
			System.out.println("total amount" + totalamount);
			return totalamount;
		}

		@Override
		void displayPolicydetails() {
			System.out.println("policy number :"+policyNumber);
			System.out.println("customer name :" + customerName);
			System.out.println("premium : " +premium);
		}

}
