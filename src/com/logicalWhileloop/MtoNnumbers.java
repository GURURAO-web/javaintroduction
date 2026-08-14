package com.logicalWhileloop;

import java.util.Scanner;

public class MtoNnumbers {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter m number :");
		int m=sc.nextInt();
		System.out.println("Enter n number : ");
		int n=sc.nextInt();
	
		while(m<n) {
		
		System.out.println(m);
		m++;
		}
		
	}

}
