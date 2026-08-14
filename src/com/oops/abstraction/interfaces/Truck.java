package com.oops.abstraction.interfaces;

public class Truck implements Vehicle{

	@Override
	public void startEngine() {
		System.out.println("pull the start wire ");
	}

	@Override
	public void stopEngine() {
		System.out.println("pull the stop wire");
	}

	@Override
	public void displaycompany() {
		System.out.println("ABC Transport");
	}

	
	public void display() {
		System.out.println("guru");
	}
	

}
