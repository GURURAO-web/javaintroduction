package com.oops.practice;

import java.util.Scanner;

public class TestEmployee {

	public static void main(String[] args) {
		
		Employee e =new Employee();
		e.SetId(-101);
		e.setName("guru");
		e.setSalary(-67000.0);
		e.setBalance(5000);
		e.deposit(5000);
		e.withdraw(13000);
		
		System.out.println("id : " + e.getId());
		System.out.println("name :"+ e.getName());
		System.out.println("salary : " + e.getSalary());
		System.out.println("balance :" + e.getBalance());
	}

}
