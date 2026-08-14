package com.arrays;

import java.util.Arrays;
import java.util.Scanner;

public class MergeTwoSortArrays {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of a :");
		int n=sc.nextInt();
		int[] a=new int[n];
		for(int i=0;i<n;i++) {
			a[i]=sc.nextInt();
		}
		
		System.out.println("Enter the size of b : ");
		int m=sc.nextInt();
		int[] b=new int[m];
		for(int i=0;i<m;i++) {
			b[i]=sc.nextInt();
		}
		
		int res[]=mergetwoarrays(a,b);
		System.out.println(Arrays.toString(res));

	}
	
	static int[] mergetwoarrays(int[] a, int[] b) {
		int n=a.length;
		int m=b.length;
		
		//new array
		int[] res=new int[n + m];
		
		//int minlen = Math.min(n,m);
		
		//logic
		 int i=0,j=0;
		 int k=0;
		 
		 while(i < n && j < m) {
			 if(a[i] < b[i]) {
				 res[k++]=a[i++];
			 } else {
				 res[k++]=b[j++];
			 }
		 }
		 
		 //for remaining elements
//		 if(n==m) {
//			 return res; // res array
//		 }
		 
		 //int max=math.max(n,m);
		 //if two sizes are not equal
		 //if(max == n){
		 
		 while(i<n) {
			 res[k++]=a[i];
			 i++;
		 }
		 
		 //}
		 //else{ // max ==m 
		 
		 while(j < m) {
			 res[k++]=b[j];
			 j++;
		 }
		 
		 return res;
	}

}
