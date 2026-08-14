package logicalStatements;

import java.util.Scanner;

public class FindFactors {

static void findfactors(int n) {
	for(int i=1;i<=n;i++) {
//for(int i=1;i<=n/2;i++){		
		if(n%i==0) {
			System.out.println(i);
		}
//System.out.println(n);
	}
}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number : ");
		int a=sc.nextInt();
		
		findfactors(a);
	}

}
