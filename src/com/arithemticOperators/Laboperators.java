package com.arithemticOperators;

//1// Write a Java program to demonstrate all relational operators (==, !=, >, <, >=, <=) using two decimal numbers?
//2// Write a Java program to demonstrate all logical operators (&&, ||, !) using boolean variables?
//3//Write a Java program to check whether a number is divisible by 3 or 7 using logical operators?
//4//Write a Java program to check whether a character is a lowercase alphabet using logical operators?
//5//Write a Java program to demonstrate the conditional (ternary) operator (?:) by finding the greater of three integers?

public class Laboperators {

	public static void main(String[] args) {
		double a= 45.5;
		double b=55.5;
		double c=55.5;
		System.out.println("relational operators");
		System.out.println(a==b);
		System.out.println(a!=b);
		System.out.println(a<b);
		System.out.println(a>b);
		System.out.println(a<=b);
		System.out.println(a>=b);
		System.out.println("---------------------");
		
		System.out.println("logical operators");
		System.out.println(a < b && b==c);
		System.out.println(b>a && a>c);
		System.out.println(b<a || a<c);
		System.out.println( c > a || a>b);
		System.out.println(!(a<b));
		System.out.println("-----------------------------");
		
		double d=21;
		 String result=(d%3==0 || d%7==0) ? "true" : "false";
		System.out.println(d + " number is divisible : " +result);
		System.out.println("-----------------------------");
		
		char e='a';
		char e1='a';
		String result1=(e==e1)?"yes" : "no";
		System.out.println("Character is a lowercase alphabet :" + result1);
		
		int f=65;
		System.out.println("Character is a lowercase alphabet :" +(f >=97 || f<=122));
		
		int g=105;
		int h=165;
		int i=97;
		int result2=(g>h) ? ((g>i) ? g:i) : ((h>i) ? h:i);
		System.out.println(result2);
	}

}
