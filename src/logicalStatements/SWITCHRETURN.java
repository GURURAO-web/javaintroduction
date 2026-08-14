package logicalStatements;

//switch return and using yield keyword 

import java.util.Scanner;

public class SWITCHRETURN {
		static String marksGrade(int marks) {
		
		String grade=switch(marks/10) {
		case 9 ->{
			System.out.println("yield keyword");
			yield "A";
		}
		case 8 -> "B";
		case 7 -> "C";
		case 6 -> "D";
		case 5,4 -> "just pass";
		default -> "invalid";
		};
		return grade;
	}
	public static void main(String[] args) {
		System.out.println("main method started");
		String s;
		Scanner sc=new Scanner(System.in);
		do {
		System.out.println("Enter your marks : ");
		int marks=sc.nextInt();
		String result=marksGrade(marks);
		System.out.println("result:" + result);
		
		System.out.println("do you want to continue, enter y");
		s=sc.next();
	}while(s.equalsIgnoreCase("y"));
	System.out.println("EXIT");
	}
}
