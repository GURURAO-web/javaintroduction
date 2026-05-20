package com.corejava;

public class Bank {

	static int serial=0;
	static int accno=1235760;
	
	
	{
		serial++;
		accno++;
		 System.out.println("serial no: " + serial);
		 System.out.println("acc no: " + accno);
	}
	
	String name;
	float balance;
	long mobile;
	
 void display() {
	
	 System.out.println("name: " + name);
	 System.out.println("balance: " + balance);
	 System.out.println("mobile: " + mobile);
	System.out.println("\n");
 }
	
	public static void main(String[] args) {
		Bank b = new Bank();
		b.name="guru";
		b.balance=300;
		b.mobile=94954888;
		b.display();
		
		Bank b1 = new Bank();
		b1.name="hemanth";
		b1.balance=500;
		b1.mobile=94954888;
		b1.display();
		
		Bank b2 = new Bank();
		b2.name="rao";
		b2.balance=600;
		b2.mobile=94954888;
		b2.display();
		
	}

}
