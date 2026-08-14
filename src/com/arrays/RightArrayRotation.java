package com.arrays;

import java.util.Arrays;
import java.util.Scanner;

public class RightArrayRotation {

	static void rotatearray(int[] arr, int r) {
		int start=0;
		int end=arr.length-1;
		
		r=r % arr.length;
		//rotate total array
		reversearray(arr,start,end);
		//rotate first elements upto given value
		reversearray(arr,start,r-1);
		//rotate remaining elements from given elements to last
		reversearray(arr,r,end);
	}
	static void reversearray(int[] arr, int start, int end) {
		while(start < end) {
			int temp=arr[start];
			arr[start]=arr[end];
			arr[end]=temp;
			
			start++;
			end--;
		}
	}
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int[] arr= {1,2,3,4,5,6,7,8};
		System.out.println("Before Array Rotation : " + Arrays.toString(arr));
		System.out.println("Enter a number how many times to rotate : ");
		int r=sc.nextInt();
		
		rotatearray(arr, r);
		System.out.println("After Array Rotation : " + Arrays.toString(arr));
	}

}
