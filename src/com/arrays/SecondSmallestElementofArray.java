package com.arrays;

public class SecondSmallestElementofArray {

	public static void main(String[] args) {
		int[] arr= {10,20,30,40,50};
//		int smallest=Integer.MAX_VALUE;
//		int secondsmallest=Integer.MAX_VALUE;
		int smallest=arr[4];
		int secondsmallest=arr[4];
		
		for(int num:arr) {
			if(num<smallest) {
				secondsmallest=smallest;
				smallest=num;
			} 
			else if(num < secondsmallest && num != smallest) {
				secondsmallest=num;
			}
			}
//		if(secondsmallest==Integer.MAX_VALUE) {
		if(secondsmallest == arr[4]) {	
			System.out.println("secondsmallest value doesn't exits");
		}else {
			System.out.println("second smallest element is :"+secondsmallest);
		}
		}

}
