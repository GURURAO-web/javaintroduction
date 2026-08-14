package com.arrays;

import java.util.Arrays;

public class MinimumDiffArray {

	public static void main(String[] args) {
		int[] arr= {1,5,3,19,18,25};
		
		int min=Integer.MAX_VALUE;
		int pair1=0;
		int pair2=0;
		int[] result=new int[2];
		
		for(int i=0;i<arr.length-1;i++) {
			int diff=0;
			for(int j=i+1;j<arr.length;j++) {
				
				diff=Math.abs(arr[i]-arr[j]);
				if(diff<min) {
					min=diff;
					pair1=arr[i];
					pair2=arr[j];
					
				}
			}
		}
		result[0]=pair1;
		result[1]=pair2;
		System.out.println(min);
		System.out.println("[" + pair1 + "," + pair2 + "]");
		System.out.println(Arrays.toString(result));
		
	}

}
