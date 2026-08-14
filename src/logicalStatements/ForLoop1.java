package logicalStatements;

import java.util.Scanner;

public class ForLoop1 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number : ");
		char a=sc.next().charAt(0);
		for(int i=a;i>=1;i--) {
			System.out.println(i);
		}
	}

}
