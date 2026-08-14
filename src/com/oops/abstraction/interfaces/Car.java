package com.oops.abstraction.interfaces;

public class Car implements Vehicle{
	public void display() {
		System.out.println("child class own method");
	}
	

	@Override
	public void startEngine() {
		System.out.println("by pressing start button car starts");
	}

	@Override
	public void stopEngine() {
		System.out.println("by pressing stop button car stops");
	}


	@Override
	public void displaycompany() {
		System.out.println("ABC Transport");		
	}
	

}
