package com.TypesofMethods;
import java.util.*;
public class Typesofmethods2 {
	
	 static Scanner s=new Scanner(System.in);
// methods with arguments and return
	double trianleArea(double base, double height) {
		double areatri=0.5*base*height;
		return areatri;
		}
	
	double squareArea(float base) {
		double areasquare=base*base;
		return areasquare;
	}
	
	double rectangleArea(int length, float breadth) {
		double arearectangle=length*breadth;
		return arearectangle;
	}
	double circleArea(int radius) {
		double areacir = Math.PI*radius*radius;
		return areacir;
	}
		

	public static void main(String[] args) {
		
		Typesofmethods2 mt=new Typesofmethods2();
		
		System.out.println("enter base : ");
		double base=s.nextDouble();
		System.out.println("enter height : ");
		double hght=s.nextDouble();
		//method1 we can write like this taking variable and assign value to it and print it.
		double triarea=mt.trianleArea(base,hght);
		System.out.println("Area of Triangle : " + triarea);
		
		System.out.println("enter base : ");
		float base1=s.nextFloat();
		double squarearea=mt.squareArea(base1);
		System.out.println("Area of Square : " + squarearea);
		
		System.out.println("enter length : ");
		int length =s.nextInt();
		System.out.println("enter breadth : ");
		float breadth=s.nextFloat();
		double recarea=mt.rectangleArea(length, breadth);
		System.out.println("Area of Rectangle : " + recarea);
		
		System.out.println("enter radius : ");
		int radius=s.nextInt();
		//method 2 we can write directly without variable and print it. 
		System.out.println(mt.circleArea(radius));
	}
	

}
