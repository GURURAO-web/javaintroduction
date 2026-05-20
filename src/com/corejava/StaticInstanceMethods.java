package com.corejava;

public class StaticInstanceMethods {
	static {
		method3();
	}

	void method1() {
		System.out.println("instance method1 executed");
		method2();
		
	}
 
	void method2() {
		System.out.println("instance method2 executed");
	}
	
	static void method3() {
		System.out.println("static method executed");
		StaticInstanceMethods st=new StaticInstanceMethods();
		st.method4();
	}
	
	void method4() {
		System.out.println("method4 executed");
		method1();	
	}
	public static void main(String[] args) {
//		StaticInstanceMethods st=new StaticInstanceMethods();
//		st.method1();
//		method3();
	}

}
