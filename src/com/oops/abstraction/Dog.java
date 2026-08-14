package com.oops.abstraction;

public class Dog implements Animal{

	@Override
	public void sound() {
		System.out.println("bow bow");
	}

	@Override
	public void eat() {
		System.out.println("dog eat bone");
		
	}

	@Override
	public void sleep() {
		System.out.println("dog sleeps at nyt");
		
	}



}
