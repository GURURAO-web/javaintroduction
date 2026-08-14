package com.accessmodifiers01;

public class AccessModifiers02 {

	public static void main(String[] args) {
		System.out.println("main method started from AccessModifiers02");
//		if the constructor is private we cannot create objects, outside of the classes.
//		The constructor AccessModifiers01() is not visible
		AccessModifiers01 am=new AccessModifiers01();
		System.out.println("---------------");
//		Accesssing the private data members within the class	
		System.out.println(am.id2);
		System.out.println(am.name2);
		am.method2();
		
//		Accessing the private data members outside the classes are not possible.
//		The field AccessModifiers01.id1 is not visible
//		System.out.println(am.id1);
//		The field AccessModifiers01.name1 is not visible
//		System.out.println(am.name1);
//		The method method1() from the type AccessModifiers01 is not visible
//		am.method1();
	}

}
