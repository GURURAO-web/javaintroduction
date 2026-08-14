
package com.arrays;

import java.util.Scanner;

public class RightLeftDiagonalMatrix {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter matrix size:");
        int n = sc.nextInt();

        int[][] arr = new int[n][n];

        System.out.println("Enter matrix values:");

        // Input matrix
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        int Psum = 0;
        int Ssum = 0;

        // Calculate both diagonals
        for (int i = 0; i < n; i++) {

            // Primary / Left diagonal
            Psum += arr[i][i];

            // Secondary / Right diagonal
            Ssum += arr[i][n - 1 - i];
        }
        
//        

        // Add both diagonal sums
        int totalSum = Psum + Ssum;

        // If matrix size is odd, center element is counted twice.
        // Remove it once.
        if (n % 2 != 0) {
            totalSum -= arr[n / 2][n / 2];
        }

        System.out.println("Primary Sum   : " + Psum);
        System.out.println("Secondary Sum : " + Ssum);
        System.out.println("Total Sum     : " + totalSum);

        sc.close();
    }
}
