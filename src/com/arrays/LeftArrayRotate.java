package com.arrays;

import java.util.Arrays;
import java.util.Scanner;

public class LeftArrayRotate {
	
	static void rotateArray(int[] arr, int r) {
		int start=0;
		int end=arr.length-1;
		// used for more than arr.length
		r=r%arr.length;
		//reverse the first elements upto r given elements
		reversearray(arr,0,r-1);
		//reverse the remaining elements
		reversearray(arr,r,end);
		//reverse the entire array
		reversearray(arr,0,end);
	}
	static void reversearray(int[] arr, int start, int end){
		while(start<end) {
			int temp=arr[start];
			arr[start]=arr[end];
			arr[end]=temp;
			start++;
			end--;
		}
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int[] arr={1,2,3,4,5};
		System.out.println("before array rotation : " + Arrays.toString(arr));
		System.out.println("Enter a number how many times to rotate :");
		int r=sc.nextInt();
		
		rotateArray(arr,r);
		System.out.println("after array rotation : " + Arrays.toString(arr));
	}

}
