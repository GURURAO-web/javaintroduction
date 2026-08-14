package logicalStatements;

import java.util.Scanner;

public class PrimeNUmberOrNot2 {
	static boolean isprime(int n) {
		boolean status=true;
		
		if(n==0 || n==1) {
			return false;
			
		}
		for(int i=2;i<=n/2;i++) {
			if(n%i==0) {
				status=false;
				break;
			}
		}
		return status;
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number :" );
		int n=sc.nextInt();
		boolean status=isprime(n);
		
		if(status) {
			System.out.println("given number is prime");
		} else {
			System.out.println("given number is not prime");
		}
	}

}
