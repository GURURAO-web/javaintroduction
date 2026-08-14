package com.arithemticOperators;
//Write a Java program to demonstrate all bitwise operators (&, |, ^, ~, <<, >>, >>>) using two integers
public class BitwiseOperators1 {

	
	public static void main(String[] args) {
		
		int a=30;
		int b=60;
		int c=40;
		System.out.println("BITWISE AND & operator");
		System.out.println(true & true);//true
		System.out.println(true & false);//false
		System.out.println(false & true);//false
		System.out.println(false & false);//false
		
		System.out.println(1 & 1);//1
		System.out.println(1 & 0);//0
		System.out.println(0 & 1);//0
		System.out.println(0 & 0);//0
		
		System.out.println(45 & 23);
		System.out.println(82 & 34);
		System.out.println(76 & 24);
		System.out.println(69 & 15);
		
		System.out.println(a < b & b > c);
		System.out.println(a < b & a > b);
		System.out.println(a > c & c < a);
		System.out.println(b > c & a > c);
		System.out.println("------------------------");
		
		System.out.println("BITWISE OR  | operator");
		System.out.println(true | true);//true
		System.out.println(true | false);//true
		System.out.println(false | true);//true
		System.out.println(false | false);//false
		
		System.out.println(1 | 1);//1
		System.out.println(1 | 0);//1
		System.out.println(0 | 1);//1
		System.out.println(0 | 0);//0.
		
		
		System.out.println(45 | 23);
		System.out.println(82 | 34);
		System.out.println(76 | 24);
		System.out.println(69 | 15);
		
		System.out.println(a > b | b < c);
		System.out.println(a > b | a < b);
		System.out.println(a > c | c > a);
		System.out.println(b > c | a < c);
		System.out.println("------------------------");
		
		System.out.println("BITWISE ^ OPERATOR");
		System.out.println(true ^ true);//false
		System.out.println(true ^ false);//true
		System.out.println(false ^ true);//true
		System.out.println(false ^ false);//false
		
		System.out.println(1 ^ 1);//0
		System.out.println(1 ^ 0);//1
		System.out.println(0 ^ 1);//1
		System.out.println(0 ^ 0);//0
		
		System.out.println(45 ^ 23);//58
		System.out.println(82 ^ 34);//112
		System.out.println(76 ^ 24);//84
		System.out.println(69 ^ 15);//74
		
		System.out.println(a < b ^ b > c);
		System.out.println(a < b ^ a > b);
		System.out.println(a > c ^ c > a);
		System.out.println(b < c ^ a > c);
		System.out.println("------------------------");
		
		System.out.println("BITWISE TILD ~ OPERATOR");
		System.out.println(~5);//formula:[-(n+1)]// -6
		System.out.println(~10);//-11
		
		System.out.println("SHIFT OPERATORS LEFT SHIFT, RIGHT SHIFT");
		System.out.println(a << b); //formula : [a*2^b]
		
		System.out.println(a >> b); // formula : [a/2^b]
		
		System.out.println(a >>> b); //
		
	}

}
