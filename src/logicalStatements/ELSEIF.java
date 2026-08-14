package logicalStatements;

import java.util.Scanner;

public class ELSEIF {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter your marks : ");
		int marks=sc.nextInt();
		
		if(marks >91) {
			System.out.println("A grade");
		}
		else if(marks >=81 && marks <=90){
			System.out.println("B grade");
		} 
		else if(marks >=71 && marks <=80) {
		System.out.println("C grade");
		}
		else if(marks >=61 && marks <=70) {
			System.out.println("D grade");
		} 
		else if(marks >=51 && marks <=60) {
			System.out.println("E grade");
		}
		else if(marks >=41 && marks <=50) {
			System.out.println("pass");
		}
		else if(marks >=35 && marks <=40) {
			System.out.println("border pass");
		}
		else {
			System.out.println("FAIL");
		}
	}

}
