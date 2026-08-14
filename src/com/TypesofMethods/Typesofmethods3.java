package com.TypesofMethods;
import java.util.*;
public class Typesofmethods3 {
	//methods with no arguments and return type
	
	int getsalary() {
		int sal=0;
		return sal;
	}
	float getbonus() {
		float bon=10;
		return bon;
	}
	long getpf() {
		long pf=60;
		return pf;
	}
	double getgst() {
		double gst=50;
		return gst;
	}

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		Typesofmethods3 mt=new Typesofmethods3();
		System.out.println("enter salary : ");
		int sal=s.nextInt();
		mt.getsalary();
		System.out.println("enter bouns : ");
		float bon=s.nextFloat();
		mt.getbonus();
		System.out.println("enter pf : ");
		long pf=s.nextLong();
		mt.getpf();
		System.out.println("enter gst : ");
		double gst=s.nextDouble();
		mt.getgst();
		System.out.println("Total salary : " + (sal + bon + pf + gst));
		
		

	}

}
