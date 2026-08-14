package com.arrays;

public class ReverseArray {

	public static void main(String[] args) {
		int[] arr= {12,43,65,77,87,45};
		System.out.println("Original array");
		for(int num:arr) {
			System.out.print(num +" ");
		}
		
		int start=0;
		int end=arr.length-1;
		
		while(start < end) {
			int temp=arr[start];
			arr[start]=arr[end];
			arr[end]=temp;
			
			start++;
			end--;
		}
		System.out.println("\n Reversed array");
		for(int num:arr) {
			System.out.print( num + " ");
		}
		
	}

}
