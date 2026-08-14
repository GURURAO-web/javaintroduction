package logicalStatements;

import java.util.Scanner;

public class switchcasewithoutcolon {

	public static void main(String[] args) {
			Scanner sc=new Scanner(System.in);
			System.out.println("enter your name : ");
			String name=sc.nextLine();
			switch(name) {
			case "guru" -> {
			System.out.println("look great by character");
			System.out.println("look great by looks");
			}
			case "mani" ->
			System.out.println("looks cool");
			
			default->
				System.out.println("ready to exit");
			}
	}

}
