package com.arrays;
//
//1. Given an array of integers, move all negative numbers to the beginning while preserving the relative order of both negative and positive numbers.
//Input: [1,-2,3,-4,5,-6]
//Output: [-2,-4,-6,1, 3,5]
		
public class PositiveNmbershift {

	public static void main(String[] args) {
		int[] arr= {1,-2,3,-4,5,-6};
		int n=arr.length;
		
		//using single array
//		for(int i=0;i<n;i++) {	
//		if(arr[i] < 0) {
//			int temp=arr[i];
//			int j=i;
//			
//			while (j > 0 && arr[j-1] >=0) {
//				arr[j]=arr[j-1];
//				j--;
//			}
//			arr[j]=temp;
//		 }
//		}
//		for(int k: arr) {
//		System.out.print(k + " ");
//		}
//		
		// using double array
		int[] b=new int[n];
		int temp=0;
		for(int i=0;i<n;i++) {
			if(arr[i] < 0) {
				b[temp]=arr[i];
				temp++;
			}
		}
		for(int i=0;i<n;i++) {
			if(arr[i] > 0) {
				b[temp]=arr[i];
				temp++;
			}
		}
		
		for(int c:b) {
			System.out.print(c + " ");
		}
	}

}
