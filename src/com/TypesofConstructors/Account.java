package com.TypesofConstructors;

//1.Create an Account class with accountNumber and accountHolderName, 
//and a SavingsAccount class with balance; 
//use parameterized constructors and super() to initialize parent class variables, then display all account details.


public class Account {
	long accountNumber;
	String accountHolder;
	
	Account(){
		System.out.println("no arg constructor from account");
	}
	Account(long accountNumber, String accountHolder){
		System.out.println("2 args constructor from account");
		this.accountNumber=accountNumber;
		this.accountHolder=accountHolder;
	}
	public static void main(String[] args) {
		System.out.println("main method started from account");
			
	}

}

class SavingsAccount extends Account{
	double balance;
	
	SavingsAccount(long accountNumber,String accountHolder){
		super(accountNumber, accountHolder);
	System.out.println("2 args constructor from savings account");
	}
	SavingsAccount(double balance){
		super(54333334,"rao");
		this.balance=balance;
	}
	
	public static void main(String[] args) {
		System.out.println("main method started from saving account");
		
		SavingsAccount s1=new SavingsAccount(4567.8765);
		s1.display();
		
	}
	void display() {

		System.out.println("accountnumber :" +accountNumber);
		System.out.println("accountholder : "+accountHolder);
		System.out.println("balance : " + balance);
		System.out.println(super.accountNumber);
	}
	}
