package com.oops.inheritance;

public class TestBank {

	public static void main(String[] args) {
		BankAccount b=new BankAccount();
		b.setAccountNumber(123456789);
		b.setHolderName("guru");
		
		b.deposit(50000);
		b.deposit(10000);
		b.withdraw(50000);
		
		System.out.println("\nAccountDetails");
		System.out.println(b.getAccountNumber());
		System.out.println(b.getHolderName());
		System.out.println(b.getBalance());
	}

}
