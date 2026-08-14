package com.logicalWhileloop;

import java.util.Scanner;

public class TestLSDemoDOWHILE {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("main method started");
		String s=" ";
		do {
		
		System.out.println("Enter a number:");
		int a=sc.nextInt();
		System.out.println("Enter b number:");
		int b=sc.nextInt();
		System.out.println("Enter a Symbol:");
		char c=sc.next().charAt(0);
		
		int result=0;
		
		switch(c) {
		
		case '+' -> result=a+b;
		case '-' -> result=a-b;
		case '*' -> result=a*b;
		case '/' -> result=a/b;
		case '%' -> result=a%b;
		default -> System.out.println("Invalid sysmbol: ");
		}
		
		
		System.out.println("Resulted value is : " + result);
		System.out.println("do you want to continue : click y for yes and n for no ");
		s=sc.next();
		}while(s.equalsIgnoreCase("y"));
	}

}
