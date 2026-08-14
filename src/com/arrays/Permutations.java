package com.arrays;

import java.util.Arrays;

// 1. Write a Java program to generate all possible permutations of an integer array?
//Input:  [1, 2, 3]
//Output:
//[1, 2, 3]
//[1, 3, 2]
//[2, 1, 3]
//[2, 3, 1]
//[3, 1, 2]
//[3, 2, 1]

public class Permutations {
	
	static void generatePermutations(int[] arr, int index) {
		if(index==arr.length) {
			System.out.println(Arrays.toString(arr));
			return;
		}
		
		for(int i=index;i<arr.length;i++) {
			swap(arr,index,i);
			generatePermutations(arr,index+1);
			swap(arr,index,i);
		}
	}
		static void swap(int[] arr, int i, int j) {
			int temp=arr[i];
			arr[i]=arr[j];
			arr[j]=temp;
		}
	

	public static void main(String[] args) {
		
		int[] arr= {1,2,3};
		generatePermutations(arr,0);
		
		
		
	}

}
