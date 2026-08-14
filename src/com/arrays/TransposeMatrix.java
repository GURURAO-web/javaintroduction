package com.arrays;
//
//import java.util.Scanner;
//
//public class TransposeMatrix {
//
//	public static void main(String[] args) {
//		
//		Scanner sc = new Scanner(System.in);
//
//        System.out.print("Enter rows: ");
//        int rows = sc.nextInt();
//
//        System.out.print("Enter columns: ");
//        int cols = sc.nextInt();
//
//        int[][] matrix = new int[rows][cols];
//        int[][] transpose = new int[cols][rows];
//
//        // Input matrix
//        System.out.println("Enter matrix elements:");
//
//        for (int i = 0; i < rows; i++) {
//            for (int j = 0; j < cols; j++) {
//                matrix[i][j] = sc.nextInt();
//            }
//        }
//
//        // Transpose logic
//        for (int i = 0; i < rows; i++) {
//            for (int j = 0; j < cols; j++) {
//                transpose[j][i] = matrix[i][j];
//            }
//        }
//
//        // Print transpose
//        System.out.println("Transpose Matrix:");
//
//        for (int i = 0; i < cols; i++) {
//            for (int j = 0; j < rows; j++) {
//                System.out.print(transpose[i][j] + " ");
//            }
//            System.out.println();
//        }
//		 
//	}
//
//}


import java.util.Scanner;
public class TransposeMatrix {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of square matrix: ");
        int n = sc.nextInt();

        int[][] matrix = new int[n][n];

        System.out.println("Enter matrix elements:");

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }
        
      //before transpose matrix
        System.out.println("before transpose matrix");
        for(int i=0;i<n;i++) {
			for(int j=0;j<n;j++) {
				System.out.print(matrix[i][j] + " ");
			}
			System.out.println();
		}

        // Transpose in the same matrix
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                // Swap
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }
        
        //After transpose matrix
        System.out.println(" After Transpose Matrix:");

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
        sc.close();
    }
}


