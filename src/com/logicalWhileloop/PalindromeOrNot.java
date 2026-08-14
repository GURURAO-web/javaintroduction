package com.logicalWhileloop;

import java.util.Scanner;

public class PalindromeOrNot {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		int n=sc.nextInt();
		int temp=n;
		int rem=0;
		int rev=0;
		while(n>0) {
			rem=n%10;
			n=n/10;
			rev=rev*10+rem; 
		}
		if(rev==temp) {
			System.out.println("Palindrome");
		} else {
			System.out.println("not a palindrome");
		}
		
	}

}
