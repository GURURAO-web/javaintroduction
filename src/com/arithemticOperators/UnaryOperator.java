package com.arithemticOperators;

public class UnaryOperator {

	public static void main(String[] args) {
		int a =10;
		int b=50;
		System.out.println(+a); // +
		System.out.println(-b);// 
		
		System.out.println(++a);// ++a pre increment
		System.out.println(a++);// a++ post increment
		System.out.println(a);
		
		System.out.println(--a);
		System.out.println(a--);
		System.out.println(a);
		
		b= b++;
		System.out.println(b);
		b=++b;
		System.out.println(b);
		int c=b++;
		System.out.println(c);
	}

}
