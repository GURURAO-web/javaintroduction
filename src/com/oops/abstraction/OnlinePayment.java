package com.oops.abstraction;

public class OnlinePayment{

	public static void main(String[] args) {
		
		
		Payment1 pay;
		pay=new CreditCardPayment();
		pay.makePayment(1000);
		
		pay=new UPIPayment();
		pay.makePayment(2000);
		
		pay=new NetBanking();
		pay.makePayment(3000);
		
	}

}
