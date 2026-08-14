package logicalStatements;

import java.util.Scanner;

//1. Write a Java program to print numbers from 1 to 10 in reverse order using a for loop?
//2. Write a Java program to find the sum of the first N natural numbers?

public class LabPractice1 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number : ");
		int a=sc.nextInt();
		for(int i=a;i>=1;i--) {
			System.out.println(i);
		}
		
		System.out.println("Enter a number :");
		int b=sc.nextInt();
		int sum=0;
		for(int i=b;i>=1;i--) {
			sum=sum+i;
		}
		System.out.println(sum);
	}

}
