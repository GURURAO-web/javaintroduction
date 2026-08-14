package logicalStatements;

import java.util.Scanner;

public class MovieSwitch {

	public static void main(String[] args) {
		System.out.println("main method started");
		System.out.println("which movie do you want to watch :");
		Scanner sc=new Scanner(System.in);
		char c=sc.next().charAt(0);
		switch(c) {
		case 'G':
			System.out.println("G movie price : 150");
			break;
		case 'V':
			System.out.println("V movie price : 250");
			break;
		case 'P':
			System.out.println("P movie price : 450");
			break;
		default:
			System.out.println("invalid character");
		}
	}

}
