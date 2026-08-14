package com.TypesofConstructors;

//Constructor Chaining
//->Calling one constructor into another constructor with the 
//help of this()[this off] & super()[super off] will consider as constructor chaining.
//->this():this() will use for calling Current class Constructors.
//->super():super() will use for calling Super class constructor in sub class.
//----------------------------------------------
//this:it is a keyword to invoke current class object data members.
//super:it is a keyword to invoke parent class object data members.

//product or super or base
public class Product {
	
	String name="unknown";
	String brand="unknow";
	double price=0.0;
	String orgname="vcube";
	
	public static void main(String[] args) {
		System.out.println("main method started from product");

	}

}
//child or sub or derived
 class Mobile extends Product{
	 String name="1plus";
	 String brand="one plus";
	 double price=5000.00;
	 String orgname="codethanra";
	 
	 
	 public static void main(String[] args) {
		 System.out.println("main method started from Mobile");
		 Mobile m=new Mobile();
		 m.mobileinfo();
		 
		 //cannot use this in a static content
		 //System.out.println(this.name);
	 }
	 //this & super keyword we can use in inside instance area only like instance methods or block and constructors.
	 void mobileinfo() {
	 System.out.println(this.name);
	 System.out.println(this.brand);
	 System.out.println(this.price);
	 System.out.println(this.orgname);
	 System.out.println("--------------");
	 System.out.println(super.name);
	 System.out.println(super.brand);
	 System.out.println(super.price);
	 System.out.println(super.orgname);
	 
	 }
 }