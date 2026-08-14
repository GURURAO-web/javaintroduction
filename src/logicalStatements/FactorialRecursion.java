package logicalStatements;

import java.util.Scanner;

public class FactorialRecursion {

	static int findfactorial(int n) {
		if(n==0 || n==1) {
			return 1;
		}
		return findfactorial(n-1)*n;
	}
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number :");
		int n=sc.nextInt();
		
		int fact=findfactorial(n);
		System.out.println("factorial of a number :" + fact);
	}

}
