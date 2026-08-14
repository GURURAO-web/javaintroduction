package com.TypesofConstructors;

public class Constructors1 {
	
	int gears;
	String model;
	String brand;
	double price;
	float mileage;
	
	 Constructors1(){
		 System.out.println("No arg  Constructors ");
		    gears=5;
			model="SUV";
			brand="THAR";
			price=100000.000;
			mileage=25;
	 }
//this is a keyword is used to call the current class object data members
	 Constructors1(int gears, String model){
		 System.out.println("2 args constructors");
		 this.gears=gears;
		 this.model=model;
		 
	 }
	 Constructors1(int gears, String model, String brand){
		 System.out.println("3 args constructors");
		 this.gears=gears;
		 this.model=model;
		 this.brand=brand;
	 }
	 Constructors1(int gears, String model, String brand, double price){
		 System.out.println("4 args constructors");
		 this.gears=gears;
		 this.model=model;
		 this.brand=brand;
		 this.price=price; 
	 }
	 Constructors1(int gears, String model, String brand, double price, int mileage){
		 System.out.println("4 args constructors");
		 this.gears=gears;
		 this.model=model;
		 this.brand=brand;
		 this.price=price;
		 this.mileage=mileage;
	 }


	public static void main(String[] args) {
		System.out.println("main method started");
		
		 Constructors1 c1=new  Constructors1();
		 System.out.println("car gears : " + c1.gears);
		 System.out.println("car brand : " + c1.brand);
		 System.out.println("car model : " + c1.model);
		 System.out.println("car price : " + c1.price);
		 System.out.println("car mileage : " + c1.mileage);
		 System.out.println("_______________________________");
		 
		 Constructors1 c2=new  Constructors1(5,"creata");
		 System.out.println("car gears : " + c2.gears);
		 System.out.println("car model : " + c2.model);
		 System.out.println("car brand : " + c2.brand);
		 System.out.println("car price : " + c2.price);
		 System.out.println("car mileage : " + c2.mileage);
		 System.out.println("_______________________________");
		 
		 Constructors1 c3=new Constructors1(3,"swift","suzuki");
		 System.out.println("car gears : " + c3.gears);
		 System.out.println("car model : " + c3.model);
		 System.out.println("car brand : " + c3.brand);
		 System.out.println("car price : " + c3.price);
		 System.out.println("car mileage : " + c3.mileage);
		 System.out.println("_______________________________");
		 
		 Constructors1 c4=new Constructors1(2,"mt","yamaha",45000.00);
		 System.out.println("car gears : " + c4.gears);
		 System.out.println("car model : " + c4.model);
		 System.out.println("car brand : " + c4.brand);
		 System.out.println("car price : " + c4.price);
		 System.out.println("car mileage : " + c4.mileage);
		 System.out.println("_______________________________");	
		 
		 Constructors1 c5=new Constructors1(7,"FZ-S","royal enfield",7500.00,25);
		 System.out.println("car gears : " + c5.gears);
		 System.out.println("car model : " + c5.model);
		 System.out.println("car brand : " + c5.brand);
		 System.out.println("car price : " + c5.price);
		 System.out.println("car mileage : " + c5.mileage);
		 System.out.println("_______________________________");	

		 
		 
	}

}
