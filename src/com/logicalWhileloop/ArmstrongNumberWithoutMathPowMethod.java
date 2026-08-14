package com.logicalWhileloop;

import java.util.Scanner;
//153
public class ArmstrongNumberWithoutMathPowMethod {

	static boolean isArmstrong(int n){
		boolean status=false;
		
		int sum=0;
		int r=0;
		int n1=n;
		int temp=n;
		int count=0;
		
		while(n>0) {
		r=n%10;
		n=n/10;
		count++;
		}
		while(n1>0) {
		r=n1%10;
		n1=n1/10;
		sum=(int)(sum+Math.pow(r, count));
		}
		if(temp==sum) {
			status=true;
		}
		return status;
	}
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		int n=sc.nextInt();
		boolean status=isArmstrong(n);
		if(status) {
			System.out.println("Armstrong number");
		} else {
			System.out.println("not armstrong number");
		}
	}

}
