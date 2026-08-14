package com.arithemticOperators;

public class LogicalOperators {

	public static void main(String[] args) {
		System.out.println(true && true);// true
		System.out.println(true && false);//false
		System.out.println(false && true);//false
		System.out.println(false && false);//false
		
		int a=10;
		int b=20;
		int c=20;
		
		System.out.println(true || false && false);
		
		System.out.println("LOGICAL AND && OPERATOR");
		System.out.println(a<b && a!=c);//true
		System.out.println(a<b && a==c);//false
		System.out.println(b<a && a<c);//false
		System.out.println(a>c && c<a);//false
		System.out.println("------------------------");
		
		System.out.println("LOGICAL OR || OPERATOR");
		System.out.println(true || true);//true
		System.out.println(true || false);//true
		System.out.println(false || true);//true
		System.out.println(false || false);//false
		
		System.out.println(a<c || a<b);//true
		System.out.println(a<b || b==c);//true
		System.out.println(b>c || c>a);//true
		System.out.println(c<a || a>c);//false
		System.out.println("------------------------");
		
		System.out.println("LOGICAL NOT ! OPERATOR");
		System.out.println(!true);
		System.out.println(!(a>b));
	}

}
