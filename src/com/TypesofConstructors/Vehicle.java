package com.TypesofConstructors;


public class Vehicle {
	
	int no;
	String brand;
	String model;
	double price;
	
	
	Vehicle(){
		System.out.println("no args constructor");
		
	}
	
	Vehicle(int no, String brand){
		System.out.println("2 arg constructor");
		
		this.no=no;
		this.brand=brand;
	}
	Vehicle(int no, String brand, String model){
		System.out.println("3 args constructor");
		this.no=no;
		this.brand=brand;
		this.model=model;
	} 
	Vehicle(int no, String brand, String model, double price){
		System.out.println("4 args constructor");
		this.no=no;
		this.brand=brand;
		this.model=model;
		this.price=price;
	}

	
	
	public static void main(String[] args) {
		System.out.println("main method started");
		Vehicle v=new Vehicle();
		v.display();
		
		Vehicle v1=new Vehicle(1,"BMW");
		v1.display();
		
		Vehicle v2=new Vehicle(2,"MERCIDES","M4");
		v2.display();
		
		Vehicle v3=new Vehicle(3,"PORCHE","ZS",4500000.00);
		v3.display();

	}
	
	void display() {
		System.out.println("vehicle no : " +no);
		System.out.println("vehicle brand : " +brand);
		System.out.println("vehicle model : " +model);
		System.out.println("vehicle price : " +price);
		System.out.println("---------------------------");
	}

}
