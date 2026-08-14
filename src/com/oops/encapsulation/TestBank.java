package com.oops.encapsulation;

public class TestBank {

	public static void main(String[] args) {
		Bank b=new Bank();
		
		b.setAccountnumber(1234567890);
		b.setHoldername("dhoni");
		b.setAccountType("savings");
		
		b.deposit(10000);
		b.deposit(5000);
		
		b.withdraw(3000);
		
		System.out.println(b.getAccountnumber());
		System.out.println(b.getHoldername());
		System.out.println(b.getAccountType());
		
		b.bankdetails();
	}

}
