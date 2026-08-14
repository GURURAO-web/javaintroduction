package com.oops.practice;

public class Product {
	
	int productid;
	String productname;
	double price;
	
	Product(){
		System.out.println("no arg constructor called");
	}
	Product(int id){
		System.out.println("1 arg constructor called");
		this.productid = id;
	}
	Product(int id, String name, double price){
		System.out.println("3 arg constructor called");
		this.productid = id;
		this.productname = name;
		this.price = price;
	}
	
	void display(){
		System.out.println("pid : " +productid);
		System.out.println("Pname :" + productname);
		System.out.println("price :" + price);
	}
	public static void main(String[] args) {
		Product p1=new Product();
		p1.display();
		Product p2=new Product(1);
		p2.display();
		Product p3=new Product(10,"guru",50000);
		p3.display();
	}

}
