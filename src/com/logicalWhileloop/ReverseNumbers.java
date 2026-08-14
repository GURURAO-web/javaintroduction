package com.logicalWhileloop;

import java.util.Scanner;

public class ReverseNumbers {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number : ");
		int n=sc.nextInt();
		int rem=0;
		int rev=0;
		int temp=n;
		
		while(n>0) {
			rem=n%10;
			n=n/10;
			rev=rev*10+rem;
		}
		System.out.println(rev);
	}

}
