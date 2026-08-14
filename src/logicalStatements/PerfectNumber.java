package logicalStatements;

import java.util.Scanner;

public class PerfectNumber {

	static boolean findperfectnumber(int a) {
	boolean	status=false;
	int sum=0;
		for(int i=1;i<=a/2;i++) {
			if(a%i==0) {
				sum=sum+i;
			}
		}
		if(sum==a) {
			status=true;
		}
		return status;
	}
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number : ");
		int a=sc.nextInt();
		
		boolean status=findperfectnumber(a);
		
		if(status) {
			System.out.println("given number is perfect number");
		} else {
			System.out.println("given number is not perfect number");
		}
	}

}
