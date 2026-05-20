package com.corejava;

public class Product {
	 static String Store_name="guru";
	

	{
		System.out.println("Store name : " + Store_name);
	}
	
	int Product_id;
	String Product_name;
	int Product_price;
	
	void details() {
		System.out.println("product id : " + Product_id);
	System.out.println("product name : " + Product_name);
		System.out.println("product price : " + Product_price);
	}
	
	public static void main(String[] args) {
		Product p=new Product();
		p.Product_id=11;
		p.Product_name="rice";
		p.Product_price=1000;
		p.details();
		System.out.println("\n");
		
		Product p1=new Product();
		p1.Product_id=22;
		p1.Product_name="dal";
		p1.Product_price=5000;
		p1.details();
		System.out.println("\n");
		
		Product p2=new Product();
		p2.Product_id=33;
		p2.Product_name="biscuit";
		p2.Product_price=6000;
		p2.details();
		
	}

}
