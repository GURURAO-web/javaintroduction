package com.logicalWhileloop;

import java.util.Scanner;

//Write a Java program to check whether a given number is a Perfect Number using a while loop?
public class PerfectNumber {
	
	static boolean findperfect(int n) {
		boolean	status =false;
		
		int sum=0;
		int i=1;
		while(i<=n/2) {
			
				if(n%i==0) {
					sum=sum+i;
					
				}
			i++;
		}
		if(sum==n) {
			status=true;
		}
		return status;
	 
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number:");
		int n=sc.nextInt();
		
			 boolean status=findperfect(n);
			
			if(status) {
				System.out.println("perfect number");
			} else {
				System.out.println("not a perfect number");
			}
		
	}

}
