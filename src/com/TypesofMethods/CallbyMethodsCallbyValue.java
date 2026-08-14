package com.TypesofMethods;
import java.util.*;
public class CallbyMethodsCallbyValue {
	
//methods with no arguments and no return 
//values taken from user using scanner class
	void getOrgName(String name) {
		System.out.println("organization name : " + name);
	}
	
// methods with arguments and no return
//values taken from user using scanner class
	void addition(int a, int b) {
		System.out.println("addition of two numbers : " + (a + b));
	}
	public static void main(String[] args) {
		System.out.println("main method started");
		
		Scanner s=new Scanner(System.in);
		
		CallbyMethodsCallbyValue mv=new CallbyMethodsCallbyValue();
		
		System.out.println("enter a name : ");
		String name=s.nextLine();
		mv.getOrgName(name);
		
		
		System.out.println("enter a value : ");
		int a=s.nextInt();
		System.out.println("enter b vlaue : ");
		int b=s.nextInt();
		mv.addition(a,b);

	}

}
