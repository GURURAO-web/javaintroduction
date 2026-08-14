package com.arrays;

//Q.Declare, Create, & Initialize Array in a single line..?
//Q.WAP to print Array in Reverse order...?
//Q.What will be the max size can we give for an Array..? 2^31=2147483647
//When we use negative values for array size like -10...? It give NEGATIVEARRAYSIZEEXCEPTION.

public class TestDemo3arraysInitialization {

	public static void main(String[] args) {
		System.out.println("Main method started");
		
// Declare, Create, & Initialize Array in a single line..?
	//	int[] arr=new int[-10];
		
		int[] arr= {};
		System.out.println(arr); // Address of the object
		
		int[] arr1= {10};
		System.out.println(arr1); // Address of the object
		
//  Array in Reverse order...?
		int[] numbers= {10,20,30,40,50,60}; //0 1 2 3 4 5
		System.out.println(numbers.length);
		
	//	numbers[7]=70;
		for(int i=numbers.length-1;i>=0;i--) {
			System.out.print(numbers[i] + " ");
		}
		
		System.out.println("main method ended");
	}

}
