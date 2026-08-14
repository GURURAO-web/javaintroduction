package com.arrays;

import java.util.Scanner;

public class MaximumSubArray {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		int[] arr= {-2,1,-3,4,-1,2,1,-5,4};
		
		int max=0;
		int n=arr.length;
//		it is O(n2) time complexity
		for(int i=0;i<n;i++) {
			int sum=0;
			for(int j=i;j<n;j++) {
				
				sum +=arr[j];
			
			if(sum > max) {
				max=sum;
			
				
			}
			}
		}
		System.out.println(max);
		
//		it is O(n3) time complexity
//		for(int i=0;i<n;i++) {
//			for(int j=i;j<n;j++) {
//				int sum=0;
//				for(int k=i;k<=j;k++) {
//					sum +=arr[k];
//					
//					if(sum > max) {
//						max=sum;
//					}
//				}
//			}
//		}
//		System.out.println(max);
	}

}
