package com.logicalWhileloop;

import java.util.Scanner;

public class ReverseNumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number : ");
		int n=sc.nextInt();
		int rem;
		int temp=n;
		int rev=0;
		
		while(n>0) {
			rem=n%10;
			n=n/10;
			rev=rev*10+rem;
			
		}
	System.out.println("Reverse Number :" + rev);
	}

}
