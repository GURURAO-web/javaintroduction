package com.oops.practice;


public class Employee {
	
	private int id;
	private String name;
	private double salary;
	
	void SetId(int id) {
		if(id >= 0) {
		this.id=id;
		} else {
		System.out.println("id cannot be negative");	
		}
	}
	int getId() {
		return id;
	}
	
	void setName(String name) {
		if(name != null && !name.trim().isEmpty()) {
		this.name=name;
		} else {
			System.out.println("name cannot be empty");
		}
	}
	String getName() {
		return name;
	}
	
	void setSalary(double salary) {
		if(salary >= 0) {
		this.salary=salary;
		} else {
			System.out.println("Salary cannot be negative");
		}
	}
	Double getSalary() {
		return salary;
	}
	
	private double balance;
	private double amount;
	
	void setBalance(double balance) {
		this.balance=balance;
	}
	double getBalance() {
		return balance;
	}
	double deposit(double amount) {
		this.balance=balance+ amount;
		return balance;
	}
	double withdraw(double amount) {
		if(amount > balance) {
			System.out.println("insufficient balance");
		} else if (amount < 0){
			System.out.println("amount must be greater than zero");
		} else {
		this. balance=balance-amount;
		}
		return balance;
	}
}
