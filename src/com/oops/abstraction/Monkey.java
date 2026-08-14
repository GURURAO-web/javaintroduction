package com.oops.abstraction;

public class Monkey implements Animal{
	
	@Override
	public void hello() {
		System.out.println("hi");
		System.out.println("hi");
		System.out.println("hi");
		System.out.println("hi");
	}
	
	static void breath() {
		System.out.println("every animal breath oxygen ");
	}

//	yes we can override default methods in classes without default keyword.
//	by mistake if use default in classes we will get below error: default methods are allowed only in interfaces
	@Override
	public void walk() {
		System.out.println("Monkey can walk and also can jump!!");
	}
	
	@Override
	public void sound() {
		System.out.println("monkey sounds like khhhhhh khhhhh");
	}

	@Override
	public void eat() {
		System.out.println("monkey eats like human");
	}

	@Override
	public void sleep() {
		System.out.println("monkey sleeps on the tree");
	}
	

}
