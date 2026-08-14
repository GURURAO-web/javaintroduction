package com.oops.abstraction;

public class TestEmp {

	public static void main(String[] args) {
		Employee e;
		e=new Fulltimeemp(101,"guru",3000,5000);
		e.display();
		System.out.println(e.calculateSalary());
		
		System.out.println("------------------------");
		e=new Parttime(102,"rao",500,1000);
		e.display();
		System.out.println(e.calculateSalary());
	}

}
