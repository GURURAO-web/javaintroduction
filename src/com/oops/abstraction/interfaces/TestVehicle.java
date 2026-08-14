package com.oops.abstraction.interfaces;

public class TestVehicle {

	public static void main(String[] args) {
		Vehicle v;
		v=new Car();
		((Car) v).display();
		v.displaycompany();
		v.startEngine();
		v.stopEngine();
		
		System.out.println("--------------------");
		
		v=new Truck();
		((Truck) v).display();
		v.displaycompany();
		v.startEngine();
		v.stopEngine();
	}

}
