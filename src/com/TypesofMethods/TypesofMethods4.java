package com.TypesofMethods;
import java.util.*;
class Student{
	int std_id = 101;
	String std_name;
	double std_marks;
}

public class TypesofMethods4 {
	 static int count=0;
		 {
		 count++;
		}
	
	 static Scanner sc=new Scanner(System.in);
	void displaywelcome() {
		System.out.println("welcome to vcube");
	}
	void setStudentDetails(int std_id, String std_name, double std_marks) {
		Student s=new Student();
	}
	
	int getMarks() {
		int marks=0;
		return marks;
	}
	
	 double calculatebonusmarks(double bonus) {
		 return bonus;
	 }
	 
	 static void method1() {
		 System.out.println("welcome to java full stack");
		 
	 }
	 
	 static void method2() {
		 System.out.println("welcome to hyderabad");
	 }
	 
	 void noofStudent(int count) {
		 System.out.println("total no of students : " + count);
	 }

	public static void main(String[] args) {
		
		
		TypesofMethods4 mt=new TypesofMethods4();
		
		mt.displaywelcome();
		System.out.println("enter std_id : ");
		int std_id=sc.nextInt();
		System.out.println("enter std_name : ");
		sc.nextLine();
		String name=sc.nextLine();
		System.out.println("enter std_marks : ");
		double marks=sc.nextDouble();
		mt.setStudentDetails(std_id, name, marks);
		System.out.println("students id, name, marks : " + std_id +", " + name + "," + marks);
		System.out.println("enter std_marks : ");
		int marks1=sc.nextInt();
		System.out.println("enter bonus");
		double bonus=sc.nextDouble();
		mt.calculatebonusmarks(bonus);
		System.out.println("total marks + bonus : " + (marks+ bonus));
		method1();
		method2();
		mt.noofStudent(count);
		
	}

}
