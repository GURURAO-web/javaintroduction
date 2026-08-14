package com.arrays;

import java.util.Scanner;

public class SecondLargestElementofArray {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int[] arr= {10,20,71,76,12,9};
//		int largest=Integer.MIN_VALUE;
//		int secondlargest=Integer.MIN_VALUE;
		int largest=arr[0];
		int secondlargest=arr[0];
		
		for(int num:arr) {
			if(num>largest) {
				secondlargest=largest;
				largest=num;
			} else if(num > secondlargest && num != largest) {
				secondlargest=num;
			}
		}
		
//		if(secondlargest == Integer.MIN_VALUE) {
		if(secondlargest == arr[0]) {
			System.out.println("second largest value is not exits");
		} else {
			System.out.println("second  largest value is : " + secondlargest);
		}
		
	}

}
