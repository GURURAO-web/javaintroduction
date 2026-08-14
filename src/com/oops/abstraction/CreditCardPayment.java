package com.oops.abstraction;

public class CreditCardPayment extends Payment1{
	public void makePayment(double amount){
		System.out.println("credit card time payment" + amount);
	}
	
//	we can can all the class in child class or 
//	we can take seperate class for main method to execute all classes at one place like onlinepayment class
	public static void main(String[] args) {
		
//		Cannot instantiate the type Payment1
//		Payment1 p=new Payment1();
		
		Payment1 pay;
		pay=new CreditCardPayment();
		pay.makePayment(1000);
		
		pay=new UPIPayment();
		pay.makePayment(2000);
		
		pay=new NetBanking();
		pay.makePayment(3000);
	}
}
