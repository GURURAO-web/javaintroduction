package logicalStatements;

import java.util.Scanner;

//Core Java
//1. Write a Java program to display the selected animal?
//Main Menu:
//1 → Domestic Animals
//2 → Wild Animals
//Domestic:
//1 → Cow
//2 → Dog
//Wild:
//1 → Lion
//2 → Tiger

public class Animalswitch {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("find your animal partner: Domestic Animals OR Wild Animals");
		String a=sc.nextLine();
		String d;
		
		String f;
		do {
		switch(a) {
		case "Domestic Animals" :
			do {
			System.out.println("Domestic animals are cow and dog");
			String b=sc.nextLine();
			switch(b) {
			case "cow":
				System.out.println("cow is the domestic and god's animal");
				break;
			case "Dog":
				System.out.println("Dog is the domestic and Human friendly animal");
				break;
			default:
				System.out.println("domestic animals are not found");
			}
			System.out.println("do you wan to continue, plz enter y");
			 d=sc.nextLine();
			}while(d.equalsIgnoreCase("y"));
			break;
		case "Wild Animals":
			String e;
			do {
			System.out.println("Wild Animals are Lion and Tiger");
			String c=sc.nextLine();
			switch(c) {
			case "Lion":
				System.out.println("Lion is the king of jungle");
				break;
			case "Tiger":
				System.out.println("Tiger is the powerful animal");
				break;
			default:
					System.out.println("wild animal is not found");
			}
			System.out.println("do you wan to continue, plz enter y");
			 e=sc.nextLine();
			}while(e.equalsIgnoreCase("y"));

			break;
			default:
				System.out.println("animals are not found!");
		}
		System.out.println("do you wan to continue, plz enter y");
		 f=sc.nextLine();
		}while(f.equalsIgnoreCase("y"));

	}

}
