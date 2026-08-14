package com.oops.encapsulation;

public class TestEmp {

	public static void main(String[] args) {
		Emp e=new Emp();
		
		e.setId(111);
		e.setName("KL RAHUL");
		e.setBasicsalary(500000.00);
		e.setBonus(15000);
		e.setTax(10);
		
		System.out.println(e.getId());
		System.out.println(e.getName());
		System.out.println(e.getBasicsalary());
		System.out.println(e.getBonus());
		System.out.println(e.getTax());
		System.out.println("--------------------");
		
		e.empdetails();
	}

}
