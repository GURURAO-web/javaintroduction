package com.oops.abstraction;

public class NetBanking extends Payment1{
	 @Override
	public  void makePayment(double amount) {
		 System.out.println("net banking" +amount);
	 }

}
