package com.arrays;

import java.util.Scanner;

public class PrimeNumber {
	
	static void findprimenumber(int[] a) {
		
		for(int i=0;i<a.length;i++) {
			if(isprime(a[i])) {
				System.out.println("Prime number :  " + a[i]);
			}
		}
	}
			static boolean isprime(int n) {
				boolean status=true;
				
				if(n==0 || n==1) {
					return false;
				}
				
				for(int i=2;i<n;i++) {
					if(n%i==0) {
						status=false;
						break;
					}
				}
				return status;
			}
		

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of an array :");
		int size=sc.nextInt();
		int[] arr=new int[size];
		
		System.out.println("Enter elements based on size : ");
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
			
		}
		
		findprimenumber(arr);
	}

}
