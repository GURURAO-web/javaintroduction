package com.datatypes;

public class Wrapperclassobjectdatatypes {

	public static void main(String[] args) {
		//method 1
		//auto boxing 
		Integer x=Integer.valueOf(100);
		
		//auto-unboxing
		int i=x;
		
		//method 2
		//auto boxing
		int a=10;
		Integer b=a;
		//auto unboxing
		int c=b;
		
		System.out.println(x);
		System.out.println(i);
		
		System.out.println(a);
		System.out.println(b);
		System.out.println(c);
		
		//wrapper caching
		//if values are within range and same then only single object is created.
		//if values are within range and different then different object is created
		//if values are out-of-range and same or different then different objects are created.
		Integer z=127;
		Integer y=127;
		if(z==y) {
			System.out.println("single object created");
		} else {
			System.out.println("multile objects created");
		}	
		
	}

}
