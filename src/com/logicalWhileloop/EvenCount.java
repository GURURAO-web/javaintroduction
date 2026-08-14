package com.logicalWhileloop;

import java.util.Scanner;

 class EvenCount{
	 
	public static void main(String[] args) {
	
		Scanner sc=new Scanner(System.in);
	
		int count=0;
		
			while(count<5) {
				System.out.println("enter a even number:");
				int num=sc.nextInt();
				
			if(num%2==0) {
				count++;
				num++;
				
			}
		
		}
		
	}

}
