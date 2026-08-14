package com.arrays;

import java.util.Scanner;

public class Matrix90Rotate {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter size of matrix : ");
		int n=sc.nextInt();
		
		int[][] arr=new int[n][n];
		
		System.out.println("Enter matrix elements :");
		for(int i=0;i<n;i++) {
			for(int j=0;j<n;j++) {
				arr[i][j]=sc.nextInt();
			}
		}
			
		for(int j=0;j<n;j++) {
			for(int i=n-1;i>=0;i--) {
				System.out.print(arr[i][j] + " ");
			}
			System.out.println();
		}
	}

}
