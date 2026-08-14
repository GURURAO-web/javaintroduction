package com.TypesofConstructors;

public class Customer {
	int cid;
	String cname;
	int age;
	char gen;
	long phone;
	
	Customer(){
	this(100,"unknown"); // calling 2args constructors in no arg constructor
		System.out.println("no arg constructor");
	}
	
	Customer(int cid, String cname){
		this(cid,cname,10); // calling 3 args constructors in 2 arg constructor

	}
	Customer(int cid, String cname, int age){
		this(cid, cname ,age ,'A'); // calling 4 args constructors in 3 arg constructor

	}
	Customer(int cid,  String cname, int age, char gen){
		this(cid, cname,age,gen,987654); // calling 5 args constructors in 4 arg constructor
		
	}
	Customer(int cid, String cname,int age, char gen,long phone){
		this.cid=cid;
		this.cname=cname;
		this.age=age;
		this.gen=gen;
		this.phone=phone;
	}
	
	public static void main(String[] args) {
		System.out.println("main method started");
		
		Customer c=new Customer();
		c.cusInfo();
		
		Customer c1=new Customer(101,"guru");
		c1.cusInfo();
		
		Customer c2=new Customer(102,"hemanth",23);
		c2.cusInfo();
		
		Customer c3=new Customer(103,"chai",45,'m');
		c3.cusInfo();
		
		Customer c4=new Customer(104,"mani",55,'f',34567889);
		c4.cusInfo();
	}
	void cusInfo() {
		System.out.println("CID : " + cid);
		System.out.println("NAME : " + cname);
		System.out.println("Age : " + age);
		System.out.println("Gender : " + gen);
		System.out.println("Phone Number : " + phone);
		System.out.println("---------------------");
	}

}
