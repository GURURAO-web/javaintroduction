package com.arrays;

//WAP to print 2 dimensional array..?

public class TwoDimensionalArray {

	public static void main(String[] args) {
		int[][] arr=new int[3][4];
		
		arr[0][0]=10;
		arr[1][1]=100;
		arr[2][2]=1000;
		
//		System.out.println(arr.length); //3 --> 0 1 2
//		
//		System.out.println(arr[0].length);//4
//		System.out.println(arr[1].length);//4
//		System.out.println(arr[2].length);//4
		
		
		// for loop
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr[i].length;j++) {
				System.out.print(arr[i][j] + " ");
			}
			System.out.println();
		}
		
		System.out.println("-------------------");
		//for each loop
		for(int[] arr1:arr) {
			for(int a:arr1) {
				System.out.print(a + " ");
			}
			System.out.println();
		}
		
	}

}
