package com.TypesofVariables;

public class TypesofVariables {

	//instance variables
	
	int a;
	long l;
	String s;
	float f;
	
	// static variables
	static int a1;
	static long l1;
	static String s1;
	static float f1;
	
	void hello() {
//		 System.out.println(a2);//we cannot access local variables(within the method) in another method,access only inside method.
		System.out.println(a);//class level instance & static variables can be access in anywhere.
		System.out.println(a1);
	}
	
	public static void main(String[] args) {
		// local variables
		int a2 =10;
		long l2=123455667788l;
		String s2="guru";
		float f2=567543.235f;
		
		TypesofVariables t1=new TypesofVariables();
		System.out.println("instance");
		System.out.println(t1.a);
		System.out.println(t1.l);
		System.out.println(t1.s);
		System.out.println(t1.f);
		System.out.println("\n");
		
		System.out.println("static");
		System.out.println(a1);
		System.out.println(l1);
		System.out.println(s1);
		System.out.println(f1);
		System.out.println("\n");
		
		System.out.println("local");
		System.out.println(a2);
		System.out.println(l2);
		System.out.println(s2);
		System.out.println(f2);
		
		t1.hello();
	}

}
