package com.TypesofConstructors;

//1.Write a Java program to create a class called Student with variables id, name, and course.
//Create a no-argument constructor that assigns default values to all variables.
//Create a display() method to print the student details.
//Create an object using the no-arg constructor and display the output.

public class Student {
	int id;
	String name;
	String course;
	
	Student ()
	{
		System.out.println("no arg constructor");
		id=101;
		name="guru";
		course="javafullstack";

	}
	void display() {
		System.out.println("student id : " + id);
		System.out.println("student name : " + name);
		System.out.println("course name : " + course);
	}

	public static void main(String[] args) {
		Student s=new Student();
//		System.out.println("student id : " + s.id);
//		System.out.println("student name : " + s.name);
//		System.out.println("course name : " + s.course);
				s.display();
		
	}

}
