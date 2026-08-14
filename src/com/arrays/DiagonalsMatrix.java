package com.arrays;

import java.util.Scanner;

public class DiagonalsMatrix {

	public static void main(String[] args) {
		        Scanner sc = new Scanner(System.in);

		        System.out.print("Enter the size of matrix: ");
		        int n = sc.nextInt();

		        int[][] matrix = new int[n][n];

		        System.out.println("Enter matrix elements:");

		        for (int i = 0; i < n; i++) {
		            for (int j = 0; j < n; j++) {
		                matrix[i][j] = sc.nextInt();
		            }
		        }
		        
		        System.out.println("Matrix");
		        for (int i = 0; i < n; i++) {
		            for (int j = 0; j < n; j++) {
		                System.out.print(matrix[i][j] + " ");
		            }
		            System.out.println();
		        }

		        int primarySum = 0;
		        int secondarySum = 0;

		        for (int i = 0; i < n; i++) {
		            primarySum += matrix[i][i];
		            secondarySum += matrix[i][n - 1 - i];
		        }

		        System.out.println("Primary Diagonal Sum: " + primarySum);
		        System.out.println("Secondary Diagonal Sum: " + secondarySum);
		        System.out.println("Total Diagonal Sum: " + (primarySum + secondarySum));

		
	}

}
