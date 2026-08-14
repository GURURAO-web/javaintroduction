package com.TypesofMethods;

class Student1{
	int id;
	String name;
	int marks;
}

public class TypesofMethods5 {
	
	Student1 getStudentInf() {
		Student1 st=new Student1();
		st.id=101;
		st.name="guru";
		st.marks=45;
		return st;
	}

	public static void main(String[] args) {
		
		TypesofMethods5 mt=new TypesofMethods5();
		
		Student1 s=mt.getStudentInf();
		System.out.println(s.id);
		System.out.println(s.name);
		System.out.println(s.marks);

	}

}
