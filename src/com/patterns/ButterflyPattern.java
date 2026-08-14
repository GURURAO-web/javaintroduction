package com.patterns;

import java.util.Scanner;

public class ButterflyPattern {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		int n=6;
		
		//top
		for(int i=1;i<=n;i++) {
			//left stars
			for(int j=1;j<=i;j++) {
				System.out.print("*");
			}
			//middle spaces
			for(int j=1;j<=2*(n-i);j++) {
				System.out.print(" ");
			}
			//right stars
			for(int j=1;j<=i;j++) {
				System.out.print("*");
			}
			System.out.println();
		}
		
		//bottom
		for(int i=n-1;i>=1;i--) {
			//left stars
			for(int j=1;j<=i;j++) {
				System.out.print("*");
			}
			//middle spaces
			for(int j=1;j<=2*(n-i);j++) {
				System.out.print(" ");
			}
			//right stars
			for(int j=1;j<=i;j++) {
				System.out.print("*");
			}
			System.out.println();
		}
	}

}
