package com.TypesofConstructors;

public class Human {
	String name;
	String city;
	
	public Human() {
		System.out.println("Human class called");
	}
	public Human(String name, String city) {
		System.out.println("parametarized construction called from human");
		this.name=name;
		this.city=city;
	}
	public static void main(String[] args) {
		System.out.println("Human class main called");
	}

}
class Person extends Human{
	
	Person(String name,String city){
		super(name,city);
		System.out.println("parametarized constructor called from person");
	}
	public static void main(String[] args) {
		System.out.println("person class main called");
		
		Person p=new Person("srikanth","hyd");
		System.out.println(p.name);
		System.out.println(p.city);
	}
}