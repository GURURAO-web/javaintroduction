package com.arithemticOperators;

// Instanceof is for checking the Reference variable whether the reference is from Specified object  or not.. 
public class InstanceOfOperator {

	public static void main(String[] args) {
	
		Integer i=10;
		
		System.out.println(i instanceof Integer);
		System.out.println(i instanceof Number);
		System.out.println(i instanceof Object);
		System.out.println(null instanceof Integer);
		//System.out.println(i instanceof String);
		//Incompatible conditional operand types Integer and String
		
		String s="guru";
		System.out.println(s instanceof String);
		System.out.println(s instanceof Object);
		
		Character c='A';
		System.out.println(c instanceof Character);
		System.out.println(c instanceof Object);
	}

}
