package com.oops.encapsulation;

public class TestStudent {

	public static void main(String[] args) {
		
		Student s=new Student();
		
		s.setId(45);
		s.setName("Rohit");
		s.setMarks(200000);
		System.out.println(s.getId());
		System.out.println(s.getName());
		System.out.println(s.getMarks());
	}

}
