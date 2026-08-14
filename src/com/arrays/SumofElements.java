package com.arrays;

public class SumofElements {

	public static void main(String[] args) {
		int[] arr= {12,43,65,77,87,45};
		int sum=0;
		for(int num:arr) {
			sum +=num;
		}
		
		double avg=sum /arr.length;
		System.out.println("Average is : " + avg);
		System.out.println("Sum of elements :" + sum);
	}

}
