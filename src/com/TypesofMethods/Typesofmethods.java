package com.TypesofMethods;
import java.util.*;
public class Typesofmethods {
Scanner s=new Scanner(System.in);
// methods with no arguments and return type
//values taken by user
	int getadd() {
		System.out.println("enter integer a & b values : ");
			int a=s.nextInt();
			int b=s.nextInt();
			int sum=a+b;
			System.out.println("sum of a & b values : " + sum);
		return sum;
		
	}
	long getadd1() {
		System.out.println("enter long a & b values : ");
			long a=s.nextLong();
			long b=s.nextLong();
			long sum1=a+b;
			System.out.println("sum of a & b values : " + sum1);
		return sum1;
		
	}
	float getadd2() {
		System.out.println("enter float a & b values : ");
			float a=s.nextFloat();
			float b=s.nextFloat();
			float sum2=a+b;
			System.out.println("sum of a & b values : " + sum2);
		return sum2;
		
	}
	double getadd3() {
		System.out.println("enter double a & b values : ");
			double a=s.nextDouble();
			double b=s.nextDouble();
			double sum3=a+b;
			System.out.println("sum of a & b values : " + sum3);
		return sum3;
		
	}
	String getadd4() {
		System.out.println("enter string a & b values : ");
			String a=s.nextLine();
			String b=s.nextLine();
			String sum4=a+b;
			System.out.println("sum of a & b values : " + sum4);
		return sum4;
		
	}
	public static void main(String[] args) {
		System.out.println("main method started");
		Typesofmethods t1=new Typesofmethods();
		t1.getadd();
		t1.getadd1();
		t1.getadd2();
		t1.getadd3();
		t1.getadd4();
		
		
		

	}

}
