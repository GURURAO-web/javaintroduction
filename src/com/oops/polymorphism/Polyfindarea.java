package com.oops.polymorphism;

// WAP to print Areas of Square, Rectangle, Triangle, Circle
// Area of Square : side * side
// Area of Rectangle : length * breadth
// Area of Triangle : 0.5 * base * height
// Area of Circle : pi * r * r

import java.util.Scanner;

public class Polyfindarea {
	static Scanner sc=new Scanner(System.in);
	 void main(String[] args) {
		System.out.println("Main method started");
		
		System.out.println("Enter a side : ");
		double side=sc.nextDouble();
		double areaOfsq = findArea(side);
		System.out.println("Area of square : " + areaOfsq);
		
		System.out.println("Enter a length:");
		double length=sc.nextDouble();
		System.out.println("Enter a height:");
		double breadth=sc.nextDouble();
		double areaOfRectangle=findArea(length,breadth);
		System.out.println("Area of Rectangle : " + areaOfRectangle);
		
		System.out.println("Enter a base :");
		float base=sc.nextFloat();
		System.out.println("Enter a height:");
		double height=sc.nextDouble();
		double areaOfTriangle=findArea(base,height);
		System.out.println("Area of Triangle:" + areaOfTriangle);
		
		System.out.println("Enter a radius:");
		float radius=sc.nextFloat();
		double areaOfCircle=findArea(radius);
		System.out.println("Area of Circle :" + areaOfCircle);
		
	}
		 double findArea(double side) {
			return side * side;
		}
		double findArea(double length, double breadth) {
			return length * breadth;
		}
		double findArea(float base, double height) {
			return 0.5 * base * height;
		}
		double findArea(float radius) {
			return Math.PI * radius * radius;
		}
}
