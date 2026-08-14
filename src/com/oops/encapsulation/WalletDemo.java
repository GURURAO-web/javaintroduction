package com.oops.encapsulation;

public class WalletDemo{
	
	public static void main(String[] args) {
		MobileWallet mw=new MobileWallet(1000);
		System.out.println("current balance : " + mw.getBalance());
		mw.recharge(500);
		System.out.println("Balance : " + mw.getBalance());
		mw.deduct(300);
		System.out.println("Balance : " + mw.getBalance());
		mw.deduct(1500);
	}

}