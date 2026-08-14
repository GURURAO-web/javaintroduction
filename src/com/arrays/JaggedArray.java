package com.arrays;

import java.util.Scanner;

// Arrays of an Array called "jagged array".
public class JaggedArray {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
//		System.out.println("Main method started");
//		int[][] arr=new int[3][]; // 0 1 2
//		
//		arr[0]=new int[3]; // 0 1 2 
//		arr[1]=new int[2]; // 0 1 
//		arr[2]=new int[3]; // 0 1 2
//		for(int i=0;i<arr.length;i++) {
//			for(int j=0;j<arr[i].length;j++) {
//				System.out.print(arr[i][j] + " ");
//			}
//			System.out.println();
//		}
//		
//jagged array values from scanner
		System.out.println("Enter size of jagged array:");
		int r = sc.nextInt();
		
		int[][] ar = new int[r][];

		for (int i = 0; i < ar.length; i++) {
			
			System.out.println("Enter array size of jagged array:");
			int m = sc.nextInt();

			ar[i] = new int[m];

			System.out.println("Enter elements for jagged array:");
			for (int j = 0; j < m; j++) {
			
				ar[i][j] = sc.nextInt();
			}
		}
		for (int[] a : ar) {

			for (int k : a) {
				System.out.print(k);
			}
			System.out.println();
		}

	}

}
