package com.oops.abstraction;

public interface Animal {
	
	public static void main(String[] args){
		System.out.println("welcome to interview static methods");
		breath();
	}
	
	void sound();
	
	void eat();
	
	void sleep();
	
//	default methods is to avoid backward compatibility & to  provide generic behavoiur for all the classes.
//	if interface changes, then all implement classes have to change is consider as backward compatibility.
	
//	if any class want to change the behavior can override the default methods.
	public default void walk() {
		System.out.println("every animal walk");
		hello();
	}
	
//	yes we can acreate any number if default methods.
	public default void run() {
		System.out.println("Animal run");
		hello();
	}
	
//	static methods : To provide constant behavior for all the classes 
//	and static methods should not overriden or we cannot override.....
	public static void breath() {
		System.out.println("Every animal breath to survive");
	}
	
	default void hello() {
		System.out.println("hello");
		System.out.println("hello");
		System.out.println("hello");
		System.out.println("hello");
		System.out.println("hello");
	}
	
}
