package com.logicalWhileloop;

import java.util.Scanner;
import java.util.Random;
public class RandomNumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		Random r=new Random();
		int rand=r.nextInt(0,10);
		System.out.println(rand);
		
		for(int i=0;i<3;i++) {
			System.out.println("Guess the number");
			int n=sc.nextInt();
			
			if(n==rand) {
				System.out.println("Congratulations!!");
			}
			else if(n > rand && i<=1) {
				System.out.println("Your number is too high");
			}
			
			else if(n < rand && i<=1) {
				System.out.println("your number is too low");
			} else if(i==2) {
				System.out.println("Better luck next time!!");
			}
			
		}
		
	}

}
