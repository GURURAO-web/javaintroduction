package com.oops.inheritance.shallowcopy;

class Employee{
	int eid;
	String ename;
	Address2 address2;
	
	public Employee(int eid, String ename, Address2 address2) {
		super();
		this.eid = eid;
		this.ename = ename;
		this.address2 = address2;
	}
	
	public Employee(Employee emp) {
		super();
		this.eid = emp.eid;
		this.ename = emp.ename;
		this.address2 = new Address2(emp.address2);
	}
}

class Address2{
	String city;

	public Address2(String city) {
		super();
		this.city = city;
	}
	Address2(Address2 add){
		this.city=add.city;
	}
}


public class DeepCopy {

	public static void main(String[] args) {
		
		System.out.println("Main method started");
		
		Address2 ad=new Address2("chennai");
		
		Employee emp1=new Employee(1,"rahul",ad);
		System.out.println(emp1.eid);
		System.out.println(emp1.ename);
		System.out.println(emp1.address2.city);
		System.out.println("---------------------");
		
		Employee emp2=new Employee(emp1);
		System.out.println(emp2.eid);
		System.out.println(emp2.ename);
		System.out.println(emp2.address2.city);
		System.out.println("------------------------");
		
		emp2.address2.city="banglore";
		System.out.println(emp2.address2.city);
		System.out.println(emp1.address2.city);
		
		
	}

}
