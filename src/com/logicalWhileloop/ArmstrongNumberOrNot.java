package com.logicalWhileloop;

import java.util.Scanner;

public class ArmstrongNumberOrNot {
	
static 	boolean isArmstrong(int n) {
	boolean status=false;
	 int temp=n;
	 int n1=n;
	 int count=0;
	 int rem=0;
	 int sum=0;
	 
	 while(n>0) {
		 rem=n%10;
		 n=n/10;
		 count++;
	 }
	 
	 while(n1>0) {
		 rem=n1%10;
		 n1=n1/10;
//Without using Math.Pow 
		 int power=1;
		 for(int i=1;i<=count;i++) {
			 power=power*rem;
		 }
		 sum=sum+power;
	 }
	 
	 if(temp==sum) {
	 status=true;
	 } 
	return status;
}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number : ");
		 int n=sc.nextInt();
		 boolean status=isArmstrong(n);
		 if(status) {
			 System.out.println("Armstrong");
		 } else {
			 System.out.println("Not an Armstrong");
		 }
	}
	
}
