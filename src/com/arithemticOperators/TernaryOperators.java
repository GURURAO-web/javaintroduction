package com.arithemticOperators;
import java.util.*;

// Ternary operators
// ? :
//syntax : (condition) ? (statement1) : (statement2);

public class TernaryOperators {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int a=30;
		int b=20;
		int c=40;
		int max=(a>b)? a:b;
		int max1=(a<b)? a:b;
		System.out.println("max value from given numbers : " + max1);
		System.out.println("max value from given numbers : " + max);
		
	//check age eligibility for driving 
		System.out.println("enter your age :");
		int age =sc.nextInt();
		String eligibility =(age > 18) ? "YES" : "NO";
		System.out.println("This person eligible for driving : " + eligibility );
		
		//largest value from given numbers
		int result=(a>b) ? ((a>c)?a:c) : (b>c) ? b:c;
		System.out.println("largest value is : " + result);
	}

}
