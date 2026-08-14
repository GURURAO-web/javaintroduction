package com.patterns;

public class NumberInvertedPyramid {

	public static void main(String[] args) {
		int n=6;
		for(int i=1;i<=n;i++) {
			int x=i;
			for(int j=1;j<=i;j++) {
				System.out.print(" ");
			}
			for(int k=n;k>=i;k--) {
				System.out.print(" "+x);
				x++;
			}
			System.out.println();
		}
	}

}
