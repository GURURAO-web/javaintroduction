package com.logicalWhileloop;

import java.util.Scanner;

public class NthPrimeNumber {
	
	static boolean findprime(int n){
	boolean	status=true;
		if(n==0 || n==1) {
			status=false;
		}
		for(int i=2;i<=n/2;i++) {
			if(n%2==0) {
				status=false;
				break;
			}
		}
		return status;
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number of prime series you want : ");
		int n=sc.nextInt();
		System.out.println("Enter Nth prime number you want:");
		int p=sc.nextInt();
		int count=0;
		
		
		for(int i=1;i<n;i++) {
			if(findprime(i)) {
				count++;
				if(count==p)
				System.out.println("Nth prime number is :" + i);
			}
		}
	}

}
