package com.corejava;

public class STATICINSTANCE {
	// Declaration
	
	// instance variables
	int jid;
	String jname;
	
	// static variables
	static int id;
	static String name;

	public static void main(String[] args) {
		System.out.println("welcome to java!");
		
		// Accessing static variables
		System.out.println(id);//0
		System.out.println(name);//null
		
		// why only 0 & null ? - because it gives default values in jvm.
		//Accessing instance variables only by creating object.
		//instance variables can't directly accessed by the main method
		
		//LHS is class name
		// guru is object reference variable 
		//RHS is object creation
		// new is a keyword to create an object
		//right Welcome is constructor calling.
		STATICINSTANCE guru = new STATICINSTANCE();
		System.out.println(guru.jid);//0
		System.out.println(guru.jname);//null
	}
}
