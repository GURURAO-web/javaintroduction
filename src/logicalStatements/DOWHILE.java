package logicalStatements;

import java.util.Scanner;

public class DOWHILE {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String s1;
		do {
		System.out.println("enter a value");
		int a=sc.nextInt();
		System.out.println("enter b value");
		int b=sc.nextInt();
		System.out.println("enter operator");
		char sym=sc.next().charAt(0);
		
		double result=0.0;
		
		switch(sym) {
		case '+'-> result=a + b;
		case '-'-> result=a - b;
		case '*'-> result=a * b;
		case '/'-> result=a / b;
		case '%'-> result=a % b;
		default->System.out.println("invalid value");
		
		}
		System.out.println("result : " + result);
		System.out.println("if you want to continue : enter y . if you want to exit enter n");
		s1=sc.next();
		} while(s1.equalsIgnoreCase("y"));
			System.out.println("exit");
		}
	}

