package logicalStatements;

import java.util.*;

public class NestedIf {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter your name : ");
		String name=sc.nextLine();
		
		System.out.println("enter yop :");
		int yop=sc.nextInt();
		if(yop >=2025 || yop==2026) {
			System.out.println("eligible");
		
			System.out.println("enter branch :");
			sc.nextLine();
		String branch=sc.nextLine();
		
		if(branch.equals("cse") ) {
			System.out.println("eligible");
			
			boolean relocate =sc.nextBoolean();
			if(relocate=true) {
				System.out.println("eligible");
				
			System.out.println("enter percentage ");
			int percentage =sc.nextInt();
		if(percentage > 75) {
			System.out.println("eligible");

			System.out.println("are you willing to relocate :");
			String location =sc.next();
			if(location.equals("hyd")) {
			System.out.println("eligible");
		
			System.out.println("programmig language:");
			String programminglan=sc.next();
			if(programminglan.equals("java")) {
				System.out.println("eligible");
			
			}else {
					System.out.println("not eligible");
				}
		}
			else {
				System.out.println("not eligible");
			}
		}
		else {
			System.out.println("not eligible");
		}
		}
		
		else {
			System.out.println("not eligible");
		}
		}
		else {
			System.out.println("not eligible");
		}
		}
		else {
			System.out.println("not elgible");
		}
	
	}
		
}
	


