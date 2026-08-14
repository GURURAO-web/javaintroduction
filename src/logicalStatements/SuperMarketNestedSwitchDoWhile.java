package logicalStatements;

import java.util.Scanner;

public class SuperMarketNestedSwitchDoWhile {

	public static void main(String[] args) {
		System.out.println("Super market vegetables and fruits and result of total amount");
		Scanner sc=new Scanner(System.in);
		String y1;
		String y2;
		String y3;
		
		double result=0.0;
		do {
		String s=sc.nextLine();
		switch (s) {
		case "vegetables" ->{
			System.out.println("we have vegetables");
			do {
				System.out.println("what type of vegetables you want :");
			String s1=sc.next();
			switch(s1) {
			case "tomato"->{
			System.out.println("tomota per kg 45");
			result=45 * 2;
			}
			case "potato"->{
				System.out.println("potato per kg 50");
				result=50 * 2;
			}
			case "carrot"->{
				System.out.println("carrot per kg 65");
				result=60 * 2;
			}
			default->
			System.out.println("invalid item");
		  }
		System.out.println("result : " + result);
		System.out.println("if you want to continue, enter y and to exit enter n"); 
		y1=sc.next();
			}while(y1.equalsIgnoreCase("y"));
		}
		case "fruits"->{
			System.out.println("we have fruits");
			do {
			System.out.println("what type of fruits you want :");
			String s2=sc.next();
			switch(s2) {
			case "mango"->{
				System.out.println("mango per kg 100");
				result=100*3;
			}
			case "banana"->{
				System.out.println("banana per kg 70");
				result=70*3;
			}
			case "apple"->{
				System.out.println("apple per pg 300");
				result=300*2;
			}
			default->
			System.out.println("invalid item");
			}
			System.out.println("result : " + result);
			System.out.println("if you want to continue, enter y and to exit enter n"); 
			y2=sc.next();
				}while(y2.equalsIgnoreCase("y"));
		}
		default->System.out.println("invalid items, not having!");
		}
		System.out.println("result : " + result);
		System.out.println("if you want to continue, enter y and to exit enter n"); 
		y3=sc.next();
			}while(y3.equalsIgnoreCase("y"));
		System.out.println("EXIT");
	}

}
