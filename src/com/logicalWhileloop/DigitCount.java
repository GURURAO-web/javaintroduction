package com.logicalWhileloop;

import java.util.Scanner;

public class DigitCount {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number :");
		int n=sc.nextInt();
		int rem;
		int count=0;
		
		while(n>0) {
			rem=n%10;
			n=n/10;
			count++;
		}
		System.out.println("Digit count: " + count);
	}

}
