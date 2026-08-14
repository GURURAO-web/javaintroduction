package com.TypesofConstructors;

//Java- Create a Java program with a parent class and a child class to demonstrate all uses of the this and super keywords.
//tasks-
//1.Use this to refer to the current class instance variable.
//2.Use this() to invoke another constructor in the same class.
//3.Use this to invoke a current class method.
//4.Pass this as an argument to a method.
//5.Pass this as an argument to a constructor.
//6.Return the current class object using this.
//7.Use super to access a parent class variable.
//8.Use super to invoke a parent class method.
//9.Use super() to invoke a parent class constructor.

public class Constructors2 {
	int id;
	String name;
	String location;
	double salary;
	
	Constructors2(){
		System.out.println("no arg constructor from constructors2");
		this(101,"guru");
	}
	Constructors2(int id, String name){
		System.out.println("2 arg constructor from constructors2");
		this(id, name, "kphb",32000);
	}
	Constructors2(int id, String name, String location, double salary){
		super();
		System.out.println("4 arg constructor from constructors2");
		this.id=id;
		this.name=name;
		this.location=location;
		this.salary=salary;
	}
	Constructors2 methodarg() {
		System.out.println("passing this as an argument"+this);
		return this;
	}
	public static void main(String[] args) {
		System.out.println("main method started from constructor2");
	}

}

class Vcube extends Constructors2{
	
	Vcube(){
		this(501,"rao");
		System.out.println("no arg constructor from vcube");
	}
	Vcube(int id,String name){
		this(id,name,"sr nagar",99000.0);
		System.out.println("2 arg constructor from vcube");
	}
	Vcube(int id, String name, String location, double salary){
		super();
		System.out.println("4 arg constructor from vcube");
		this.id=id;
		this.name=name;
		this.location=location;
		this.salary=salary;
	}
	public static void main(String[] args) {
		System.out.println("main method started from vcube");
		Vcube v= new Vcube(99,"mani");
		v.display();
		Vcube v1=new Vcube(88,"krishna","ammerpet",12000);
		v1.display();
	}
	
	void display() {
		System.out.println("id : " + this.id);
		System.out.println("name : " + this.name);
		System.out.println("location : " + this.location);
		System.out.println("salary : " + this.salary);
		System.out.println("-------------------------");
		System.out.println("id : " + super.id);
		System.out.println("name : " + super.name);
		System.out.println("location : " + super.location);
		System.out.println("salary : " + super.salary);
		System.out.println("*******************************");
	}
}
