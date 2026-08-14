package com.arrays;

// WAP to read the elements from console through scanner..?
// WAP to print min and max values..?
import java.util.Scanner;

public class TestDemo5arraysUserElements {

	static void findMaxMin(int[] n) {
		int min=n[0];
		int max=n[0];
		
		for(int n1:n) {
			
			if(n1<min) {
				min=n1;
			} else if(n1>max) {
				max=n1;
			}
		}	
			System.out.println("Min value is :" + min);
			System.out.println("Max value is :" + max);
		
	}
	
	public static void main(String[] args) {
		System.out.println("main method started");
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a size of an array:");
		
// Taking array values from user using scanner
		int size=sc.nextInt();//5
		
		int[] arr=new int[size];
		
		System.out.println("Enter the elements based on the sixe of the array");
		for(int i=0;i<size;i++) {
			arr[i]=sc.nextInt();
		}
		
		// calling findMaxMin method
		findMaxMin(arr);
		
		System.out.println("main method ended");
	}

}
