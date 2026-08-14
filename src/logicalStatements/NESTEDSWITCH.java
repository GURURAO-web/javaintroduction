package logicalStatements;

import java.util.Scanner;

public class NESTEDSWITCH {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("hello!");
		String c;
		do {
		System.out.println("veg or non veg or egg");
		String s=sc.nextLine();
		String a;
		
		switch(s) {
		case "veg" :
			System.out.println("Homely food ");
			System.out.println("we have only veg items like");
			System.out.println("pulihora");
			System.out.println("dosa");
			System.out.println("pongal");
			do {
			System.out.println("which item do you like:");
			String s1=sc.nextLine();
			switch(s1) {
			case "pulihora":
				System.out.println("every one's fav pulihora");
				break;
			case "dosa":
				System.out.println("rarely food dosa");
				break;
			case "pongal":
				System.out.println("god's food pongal");
				break;
				default :
					System.out.println("invalid item");
			}
			System.out.println("if you another item, plz enter y");
			a=sc.nextLine();
			}while(a.equalsIgnoreCase("y"));
			System.out.println("exit");
			break;
		
		case "nonveg":
			String b;
			System.out.println("no one can beat us");
			
			System.out.println("we have only nonveg items like ");
			System.out.println("biriyani");
			System.out.println("palav");
			System.out.println("fish");
			do {
			System.out.println("which item do you want:");
			String s2=sc.nextLine();
			
			switch(s2) {
			case "biriyani":
				System.out.println("every one's fav -biriyani");
				break;
			case "palav":
				System.out.println("rarely food palav");
				break;
			case "fish":
				System.out.println("nellore chappala pulusu");
				break;
			default :
				System.out.println("invalid item");
			}
			
			System.out.println("if you another item, plz enter y");
			b=sc.nextLine();
			}while(b.equalsIgnoreCase("y"));
			System.out.println("exit");
			break;
			
		case "egg":
			System.out.println("veg + nonveg");
			break;
		
		default :
			System.out.println("not in menu");
		}
		System.out.println("do you want to continue , plz enter y");
		c=sc.next();
		sc.nextLine();

		}while(c.equalsIgnoreCase("y"));
		System.out.println("exit");
		
	}

}
