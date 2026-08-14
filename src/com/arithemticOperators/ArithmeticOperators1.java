package com.arithemticOperators;

public class ArithmeticOperators1 {
	int a=80;
	int b=40;
	
	int sum=a+b;
	int difference=a-b;
	int product=a*b;
	float quotient=a/b;
	int remainder=a%b;
	
	
	
		
		double perimeter (double length , double width) {
			return 2* (length*width);
		}
		
		public static void main(String[] args) {
			ArithmeticOperators1 a=new ArithmeticOperators1();
			System.out.println("adddition of two values : " + a.sum);
			System.out.println("differene of two values : " + a.difference);
			System.out.println("product of two values : " + a.product);
			System.out.println("quotient of two values : " + a.quotient);
			System.out.println("remainder of two values : " + a.remainder);
			System.out.println("-----------------------------");
			
			int length=5;
			float width=3.5f;
			double Area=length* width;
			System.out.println("area of rectangle : " +Area);
			double perimetervalue=2*length*width;
			System.out.println("perimeter of rectangle : " + perimetervalue);
			System.out.println("-----------------------------");
			
			int c=80;
			int d=60;
			System.out.println("adddition of two values : " + (c+d));
			System.out.println("differene of two values : " + (c-d));
			System.out.println("product of two values : " + (c*d));
			System.out.println("quotient of two values : " + (c/d));
			System.out.println("remainder of two values : " + (c%d));
			System.out.println("-----------------------------");
	}
		

}
