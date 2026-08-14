package com.logicalWhileloop;

import java.util.Scanner;

//1. Write a Java program to print all Perfect Numbers between 1 and N?
	//Input: Enter the value of N: 30
	//Output: Perfect Numbers between 1 and 30 are: 6 28

public class PerfectNumberFromNtoN {

	static boolean findperfectnumber(int n) {
		boolean status=false;
		int i=1;
		int sum=0;
		while(i<=n/2) {
			if(n%i==0) {
				sum = sum+i;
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
		System.out.println("Enter a number : ");
		int n=sc.nextInt();
		int sum=0;
		
		boolean status=findperfectnumber(n);
		if(status) {
			System.out.println("perfect number");
		} else {
			System.out.println("not perfect number");
		}
		
		for(int i=1;i<=n;i++) {
			
			if(n%i==0) {
				sum=sum+i;
			}
		}
		if(sum==n) {
			System.out.println(n);
		}
	}

}
