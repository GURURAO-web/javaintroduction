package com.arrays;

import java.util.Scanner;

public class maximumcontisubarraylen {
	
	
	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter array size :");
		int n =sc.nextInt();
		int[] arr=new int[n];
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		
		// logic
		int count=1;
		int max=1;
		for(int i=0;i<n-1;i++) {
			int diff=Math.abs(arr[i] - arr[i+1]);
			if(diff == 1) {
				count += 1;
				if(count > max) {
					max=count;
				}
			}
			else {
				count =1;
			}
		}
		//print
		System.out.println(max);
	}

}
