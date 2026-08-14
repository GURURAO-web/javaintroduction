package com.arrays;

import java.util.Arrays;

public class LabPractice {

	public static void main(String[] args) {
		int[] arr= {12,34,56,76};
		
		int smallest=Integer.MAX_VALUE;
		int secondsmallest=Integer.MAX_VALUE;
		
		for(int num:arr) {
			if(num < smallest) {
				secondsmallest=smallest;
				smallest=num;
			} 
			else if(num < secondsmallest && num !=smallest) {
				secondsmallest=num;
			}
		}
			if(secondsmallest ==Integer.MAX_VALUE) {
				System.out.println("secondsmallest not exist");
			} else {
				System.out.println("second smallest :" + secondsmallest);
			}		
	}

}
