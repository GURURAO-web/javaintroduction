package com.oops.encapsulation;

public class MobileWallet {
	
	private double walletBalance;
	
	MobileWallet(double balance){
		if(balance >= 0) {
			walletBalance = balance;
		} else {
			walletBalance =0;
		}
	}
	
	public void recharge (double amount) {
		if(amount >0) {
			walletBalance +=amount;
			System.out.println("Recharge Successfull");
		} else {
			System.out.println("Recharge amount must be grater than 0");
		}
	}
	
	public void deduct(double amount) {
		if(amount <=0) {
			System.out.println("Deduction amount must be grater than 0");
		}
		else if(amount > walletBalance) {
			System.out.println("Insufficient Balance");
		}
		else {
			walletBalance -= amount;
			System.out.println("Amount deducted successfully");
		}
	}
	public double getBalance() {
		return walletBalance;
	}
}


