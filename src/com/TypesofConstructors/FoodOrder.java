package com.TypesofConstructors;

//Core Java
//Food Delivery System: Create a class FoodOrder with fields orderId, customerName, restaurantName, itemName, quantity, and price. Implement appropriate constructors and create the following objects
//FoodOrder order1 = new FoodOrder(101, "Siva", "Chicken Biryani");
//FoodOrder order2 = new FoodOrder(102, "Reddy", "P102aradise", "Mutton Biryani", 2);
//FoodOrder order3 = new FoodOrder(103, "Kumar", "Mehfil", "Fried Rice", 3, 450);

public class FoodOrder {
	int orderid;
	String customername;
	String restaurantname;
	String itemname;
	int quantity;
	double price;
	
	FoodOrder(){
		orderid=100;
		customername="guru";
		restaurantname="mehfil";
		itemname="biriyani";
		quantity=2;
		price=500;
	}
	
	FoodOrder(int orderid, String customername, String itemname){
		this.orderid=orderid;
		this.customername=customername;
		this.itemname=itemname;
	}
	FoodOrder(int orderid, String customername, String restaurantname,String itemname,int quantity){
		this.orderid=orderid;
		this.customername=customername;
		this.restaurantname=restaurantname;
		this.itemname=itemname;
		this.quantity=quantity;
	}
	FoodOrder(int orderid, String customername, String restaurantname,String itemname,int quantity,double price){
		this.orderid=orderid;
		this.customername=customername;
		this.restaurantname=restaurantname;
		this.itemname=itemname;
		this.quantity=quantity;
		this.price=price;
	}
	
	void display() {
		System.out.println("order id : " + orderid);
		System.out.println("customer name : " + customername);
		System.out.println("restaurant name : " + restaurantname);
		System.out.println("item name : " + itemname);
		System.out.println("quantity : " + quantity);
		System.out.println("price : " + price);
		System.out.println("*****************************");
	}
	public static void main(String[] args) {
		FoodOrder fo=new FoodOrder();
			fo.display();
//		System.out.println("order id : " + fo.orderid);
//		System.out.println("restaurant name : " + fo.restaurantname);
//		System.out.println("item name : " + fo.itemname);
//		System.out.println("quantity : " + fo.quantity);
//		System.out.println("price : " + fo.price);
//		System.out.println("*****************************");
		
		FoodOrder fo1=new FoodOrder(101, "siva","chicken biriyani") ;
		fo1.display();
		
		FoodOrder fo2=new FoodOrder(102, "Reddy", "P102aradise", "Mutton Biryani", 2) ;
		fo2.display();
		
		FoodOrder fo3=new FoodOrder(103, "Kumar", "Mehfil", "Fried Rice", 3,450) ;
		fo3.display();
		
	}

}
