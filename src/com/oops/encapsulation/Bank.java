package com.oops.encapsulation;

public class Bank {
	private long Accountnumber;
	private String Holdername;
	private String AccountType;
	private double balance;
	
	public long getAccountnumber() {
		return Accountnumber;
	}
	public void setAccountnumber(long accountnumber) {
		int count=0;
		long temp=accountnumber;
		while(temp>0) {
			temp=temp/10;
			count++;
		}
		if(count == 10) {
			this.Accountnumber = accountnumber;
			} else {
				System.out.println("invalid accnumber");
			}
	}
	public String getHoldername() {
		return Holdername;
	}
	public void setHoldername(String holdername) {
		int count=holdername.length();
		if(count >= 3) {
		this.Holdername = holdername;
		} else {
			System.out.println("Invalid name");
		}
	}
	public String getAccountType() {
		return AccountType;
	}
	public void setAccountType(String accountType) {
		if(accountType != null && 
				(accountType.equalsIgnoreCase("savings") || 
						accountType.equalsIgnoreCase("current"))) {

		this.AccountType = accountType;
	}
	}
	
	public void deposit(double amount){
		if(amount >0) {
			this.balance = balance +amount;
			System.out.println("succesfully deposit");
		} else {
			System.out.println("Invalid amount");
		}
	}
	
	public void withdraw(double amount) {
		if(amount <balance && amount >0) {
			this.balance = balance - amount;
			System.out.println("succesfully withdraw");
		}else {
			System.out.println("withdraw unsuccessfully");
		}
	}
	
	public double newbalance() {
		return balance;
	}
	public void bankdetails(){
		System.out.println(Accountnumber);
		System.out.println(Holdername);
		System.out.println(AccountType);
		System.out.println(balance);
	}

}
