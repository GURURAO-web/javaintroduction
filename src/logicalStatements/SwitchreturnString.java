package logicalStatements;

import java.util.Scanner;

public class SwitchreturnString {

	static String seasonInfo(int month) {
		String mon = switch (month) {
		case 1, 2, 3 -> {
			System.out.println("It is very hot");
			yield "SUMMER";
		}
		case 4, 5, 6 -> "RAINING";
		case 7, 8, 9 -> "AUTUMN";
		default -> "invalid";
		};
		return mon;
	}

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		String d;
		do {
			System.out.println("enter month number : ");
			int month = sc.nextInt();
			String result = seasonInfo(month);
			System.out.println("result : " + result);
			System.out.println("do you want to continue, enter y :");
			d = sc.next();
		} while (d.equalsIgnoreCase("y"));
		System.out.println("exit");

	}

}
