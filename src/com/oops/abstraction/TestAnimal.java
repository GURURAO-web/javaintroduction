package com.oops.abstraction;

//import java.util.ArrayList;
//import java.util.List;

public class TestAnimal {

	public static void main(String[] args) {
		System.out.println("main method started");
		
//		List<Integer> al=new ArrayList<>();
//		al.add(10);
		
		System.out.println("Cat info");
		Animal c=new Cat(); // Abstraction with up-casting
		c.eat();
		c.sleep();
		c.sound();
		c.walk();
		c.run();
		
//		Generally, static methods from classes can access through object reference varibles & class names
//		but static methods from interfaces,
//		we cannot access through object reference variables,
//		 we must call it with interface name only.
//		 This static method of interface Animal can only be accessed as Animal.breath
		
//		c.breath(); //CE:
		Animal.breath();
		
		System.out.println("----------------------");
		System.out.println("Dog info");
		Dog d=new Dog();
		d.eat();
		d.sleep();
		d.sound();
		d.walk();
		
		System.out.println("----------------------");
		System.out.println("Monkey Info");
		Monkey m=new Monkey();
		m.eat();
		m.sleep();
		m.sound();
		m.walk();
		m.hello();
	}

}
