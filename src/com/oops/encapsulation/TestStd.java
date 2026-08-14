package com.oops.encapsulation;

public class TestStd {

	public static void main(String[] args) {
		
		Std s=new Std();
		
		s.setStdid(101);
		s.setStdname("guru");
		s.setStdmarks(100);
		System.out.println(s.getStdid());
		System.out.println(s.getStdname());
		System.out.println(s.getStdmarks());
	}

}
