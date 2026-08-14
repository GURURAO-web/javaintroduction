package com.oops.encapsulation;

public class Testperson {

	public static void main(String[] args) {
		Person p=new Person();
		
		p.setPage(23);
		p.setPid(101);
		p.setPname("virat");
		System.out.println(p);
		
		Person p1=new Person(102,"rohit",25);
		System.out.println(p1);
	}

}
