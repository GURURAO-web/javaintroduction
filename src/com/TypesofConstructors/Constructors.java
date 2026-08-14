package com.TypesofConstructors;

//IMP INTERVIEW QUESTION
//Already java compiler providing default constructor, then why we need no arg constructor..?
//A. While creating an object if we want to load user defined data manually, Instead of jvm given values.
public class Constructors {

	int id;
	String name;
	
	//no arg constructor
	Constructors(){
		System.out.println("No arg constructor called");
	}
	
	public static void main(String[] args) {
		System.out.println("main method started");
		
//Every program has default constructor. we can't see it
//It is created by the java Compiler		
//NOTE 1: The below object is created with the help of "default constructor"
//NOTE 2: After creating new constructor.The below object is created with the help of "no arg constructor".		
		Constructors c=new Constructors();
		System.out.println(c.id);
		System.out.println(c.name);
	}

}
