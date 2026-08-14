package com.arithemticOperators;

public class AssignmentOperator {

	public static void main(String[] args) {
		int a=10;
		int b=20;
		int result=0;
		 a +=40;
		 a -=40;
		 a *=40;
		 a /=40;
		 
		 result=(int)(a+4.5);
// where doubles values are tried to assign it will give type mismatch Compile error we can overcome by using += operator.		 
		 result +=4.5;
		System.out.println("a value :" + a);
		System.out.println("result :" + result);
	}

}
