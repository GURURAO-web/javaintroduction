package com.arrays;

import java.util.Scanner;

public class Matrix {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter how many rows you want :");
		int r = sc.nextInt();
		System.out.println("Enter how many columns you want :");
		int c=sc.nextInt();
		
		int[][] matrix =new int[r][c];
		
		System.out.println("enter values : ");
		for(int i=0;i<matrix.length;i++) {
			for(int j=0;j<matrix.length;j++) {
				matrix[i][j]=sc.nextInt();
			}
		}
		System.out.println("Matrix");
		for(int i=0;i<r;i++) {
			for(int j=0;j<c;j++) {
				System.out.print(matrix[i][j] + " ");
			}
			System.out.println();
		}
		
	}

}
