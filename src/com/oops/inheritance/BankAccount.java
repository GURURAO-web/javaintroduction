package com.oops.inheritance;

public class BankAccount {
	
	private long accountNumber;
	private String holderName;
	private double balance;
	
	public void setAccountNumber(long accountNumber) {
		this.accountNumber=accountNumber;
	}
	public void setHolderName(String holderName) {
		this.holderName=holderName;
	}
	public long getAccountNumber() {
		return accountNumber;
	}
	public String getHolderName() {
		return holderName;
	}
	
	public double getBalance() {
		return balance;
	}
	
	public void deposit(double amount) {
		balance +=amount;
		System.out.println("deposited : " + amount);
	}
	
	public void withdraw(double amount) {
		if(amount <= balance) {
			balance -=amount;
			System.out.println("Withdraw : " +amount);
		} else {
			System.out.println("Insufficient balance");
		}
	}
}
