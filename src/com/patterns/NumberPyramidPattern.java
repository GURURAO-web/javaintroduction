package com.patterns;

public class NumberPyramidPattern {

	public static void main(String[] args) {
		int n=6;
		int i;
		for(i=1;i<=n;i++) {
			for(int j=n;j>=i;j--) {
				System.out.print(" ");
			}
			for(int k=1;k<=i;k++) {
				System.out.print(" "+i);
			}
			System.out.println();
		}
	}

}
