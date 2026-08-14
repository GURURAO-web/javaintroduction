package com.arithemticOperators;

//1. Find the following expressions outputs?
//int m = 7;
//int n = m++ + --m + ++m;
//2. int x = 3;
//int y = x++ + ++x + x-- + --x;

public class LabOperators2 {

	public static void main(String[] args) {
		int m=7;
		int n=m++ + --m + ++m;
		System.out.println(n);
		
		int x=3;
		int y=x++ + ++x + x-- + --x;
		System.out.println(y);
		
		// leap year or not
		int year=2016;
		if(year % 4 ==0 && year % 100 !=0) {
			System.out.println("leap year");
		} else {
			System.out.println("non leap year");
		}
		
		// even or not
		int a=45;
		if(a % 2 == 0) {
			System.out.println("even");
		} else {
			System.out.println("odd");
		}
	}

}
