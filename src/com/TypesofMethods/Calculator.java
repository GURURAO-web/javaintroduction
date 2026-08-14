package com.TypesofMethods;
import java.util.*;

public class Calculator {
	
Scanner sc=new Scanner(System.in);
//methods with no arguments and no return type
	void add() {
		System.out.println("Enter a and b values :");
		int a=sc.nextInt();
		int b=sc.nextInt();
		System.out.println("sum of " + a + " and " + b + " numbers : " +(a+b));
	}
// methods with arguments and no return type
	void add(int c, int d) {
		
		System.out.println("sum of " + c +" and " + d + " numbers : " +(c+d));
	}
	// values taken while method calls
	void add(int e, int f, int g) {
		
		System.out.println("sum of " + e +" and " + f + " and " + g + " numbers : " +(e+f+g));
	}
	
	
	void subtract() {
		System.out.println("Enter a and b values :");
		int a=sc.nextInt();
		int b=sc.nextInt();
		System.out.println("diff of " + a + " and " + b + "numbers : " + (a-b));
	}
	void subtract(int c, int d) {
		System.out.println("diff of " + c + " and " + d + " numbers : " + (c-d));
	}
	void subtract(int e, int f, int g) {
		System.out.println("diff of " + e + " and " + f + " and " + g + " numbers : " +(e-f-g));
	}
	
	void multiply() {
		System.out.println("Enter a and b values :");
		int a=sc.nextInt();
		int b=sc.nextInt();
		
		System.out.println("mul of " + a + " and " + b + "numbers : " + (a*b));
	}
	void multiply(int c, int d) {
		System.out.println("mul of " + c + " and " + d + " numbers : " + (c*d));
	}
	void multiply(int e, int f, int g) {
		System.out.println("mul of " + e + " and " + f + " and " + g + " numbers : " +(e*f*g));
	}
	
	void division() {
		System.out.println("Enter a and b values :");
		int a=sc.nextInt();
		int b=sc.nextInt();
		System.out.println("div of " + a + " and " + b + "numbers : " + (a/b));
	}
	void division(int c, int d) {
		System.out.println("div of " + c + " and " + d + " numbers : " + (c/d));
	}
	void division(int e, int f, int g) {
		System.out.println("div of " + e + " and " + f + " and " + g + " numbers : " +(e/f/g));
	}
	
	public static void main(String[] args) {
		Calculator c=new Calculator();
		c.add();
		c.add(10, 20);
		c.add(30, 40, 50);
		c.subtract();
		c.subtract(20, 10);
		c.subtract(80, 40, 20);
		c.multiply();
		c.multiply(12, 20);
		c.multiply(12, 30, 40);
		c.division();
		c.division(25, 5);
		c.division(10, 50, 100);
	}

}
