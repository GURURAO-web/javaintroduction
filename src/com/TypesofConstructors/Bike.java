package com.TypesofConstructors;

class Motor{
	
	Motor(){
		System.out.println("Motor class no arg constructor called");
	}
}

public class Bike extends Motor{
	String brand;
	String model;
	
	public Bike() {
		System.out.println("Bike class no arg constructor called");
		
	}
	public Bike(String brand, String model) {
		super();
		System.out.println("2 arg constructor called from Bike");
		this.brand=brand;
		this.model=model;
	}
	public static void main(String[] args) {
		System.out.println("main method started from Bike");
	}

}

class Cycle extends Bike{
	Cycle(){
		System.out.println("cycle class no arg constructor called");
	}
	public static void main(String[] args) {
		System.out.println("main method started from cycle");
		
		Cycle c=new Cycle();
		System.out.println(c.brand);
		System.out.println(c.model);
	}
}