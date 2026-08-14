package logicalStatements;

import java.util.Scanner;

//1. Write a Java program to print all lower case alphabets?
//2. Write a Java program to print all vowels in a lower case alphabets?

public class LabPractice3 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a asci number : ");
		int n=sc.nextInt();
		for(int i=97;i<=n;i++) {
		if(i >=97 && i<=122) {
			System.out.println((char)i + " ");
		}
		}
		
		System.out.println("Enter a character:");
		char ch=sc.next().charAt(0);
		for(char c = ch;c<='z';c++) {
			System.out.print(c + " ");
		}
	}

}
