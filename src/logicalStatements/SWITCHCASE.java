package logicalStatements;

import java.util.Scanner;

public class SWITCHCASE {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter your name : ");
		String name=sc.nextLine();
		switch(name) {
		case "guru":
			System.out.println("I am guru, not just  to survive, i came to create my own identity");
			System.out.println("always ready!");
			break;
		case "manikanta":
			System.out.println("bemavaram bullodu");
			System.out.println("handosome kurodu");
			break;
		case "krishna":
			System.out.println("looks like innocent , but not");
			System.out.println("keep smiling");
			break;
		case "hemanth":
			System.out.println("more thinker,but predict the future before");
			break;
		default:
			System.out.println("he is not in my list");
	}
}
}
