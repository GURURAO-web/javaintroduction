package com.arrays;

import java.util.Arrays;

// WAP to mix two arrays into third array ...?

public class MixingArrays {

	public static void main(String[] args) {
		System.out.println("main method started : ");
		int[] a = {1,2,3,10,20,30};
		int[] b = {4,5,6};
		
		int[] c=new int[a.length + b.length];
		
		for(int i=0;i<a.length;i++) {
			
			c[i]=a[i];
		}
		for(int i=0;i<b.length;i++) {
			c[a.length+i]=b[i];
		}
		
		for(int i=0;i<b.length;i++) {
			c[i]=a[i]+b[i];
		}
		
		System.out.println("Representing array elements : ");
		System.out.println(Arrays.toString(c));
	}

}
