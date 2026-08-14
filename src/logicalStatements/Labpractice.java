package logicalStatements;

import java.util.Scanner;

//1. Write a Java program to check whether a given character is Uppercase, Lowercase, Digit, Special Character?
//2. Write a Java program to check whether a number is even or odd?

public class Labpractice {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter character : ");
		char c=sc.next().charAt(0);
		if(c >= 'A' && c <='Z') {
			System.out.println("character is uppercase");
		}
		else if(c >='a' && c <= 'z') {
			System.out.println("character is lowercase");
		}
		else if(c >= '0' && c <='9') {
			System.out.println("character is digit");
		}
		else {
			System.out.println("given character is special character");
		}
		
		System.out.println("checking number is even or odd");
		int a=30;
		if(a % 2 ==0){
			System.out.println("number is even");
		} else {
			System.out.println("number is odd");
		}
		
	}

}
