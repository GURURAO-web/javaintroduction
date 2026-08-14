package com.TypesofConstructors;

public class Product1 {
	int p_id;
	String p_name;
	String brand;
	double price;
	float warranty;
	
	Product1(int p_id,String p_name,String brand, double price, float warranty){
		this.p_id=p_id;
		this.p_name=p_name;
		this.brand=brand;
		this.price=price;
		this.warranty=warranty;
		System.out.println("parametarized construction from product");
	}
	
	Product1(Product1 p){
		this.p_id=p.p_id;
		this.p_name=p.p_name;
		this.brand=p.brand;
		this.price=p.price;
		this.warranty=p.warranty;
	}

	void display() {
		System.out.println("product id :"+p_id);
		System.out.println("product name :"+p_name);
		System.out.println("brand :"+brand);
		System.out.println("price :"+price);
		System.out.println("warranty :"+warranty);
	}
}

class ShoppingPlatform{
	public static void main(String[] args) {
		Product1 p1=new Product1(1,"apple","samsung",45000.0,2.5f);
		
		Product1 p2=new Product1(p1);
		
		System.out.println("existing product : ");
		p1.display();
		
		System.out.println("existing product : ");
		p2.display();
		
	}
}