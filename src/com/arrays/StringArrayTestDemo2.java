package com.arrays;

public class StringArrayTestDemo2 {

	public static void main(String[] args) {
		
		String[] names=new String[500]; //0 1 2 ...500
		names[0]="guru";
		names[1]="java";
		names[2]="vcube";
		
		for(int i=0;i < names.length;i++) {
			System.out.print(names[i] + " ");
		}
		
		for(String name : names) {
			System.out.println(name+" ");
		}
	}

}
