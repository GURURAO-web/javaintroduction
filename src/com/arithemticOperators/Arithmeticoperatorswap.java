package com.arithemticOperators;

public class Arithmeticoperatorswap {
	
	public static void main(String[] args) {
		int a=10;
		int b=20;
		 a=a+b;
		 b=a-b;
		 a=a-b;
		System.out.println("using + and - operators");
		System.out.println("a : "+ a);
		System.out.println("b : "+ b);
		a=a*b;
		b=a/b;
		a=a/b;
		System.out.println("using * and / operators");
		System.out.println("a : "+ a);
		System.out.println("b : "+ b);
		
		a=a^b;
		b=a^b;
		a=a^b;
		System.out.println("using ^ operators");
		System.out.println("a : "+ a);
		System.out.println("b : "+ b);
		
	}

}
