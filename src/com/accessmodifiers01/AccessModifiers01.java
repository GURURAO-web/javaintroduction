package com.accessmodifiers01;

//For we can use 
//only public,<default>,abstract, strictfp,& final are permitted.

public class AccessModifiers01 {

	static {
		System.out.println("static block from AccessModifiers01");
	}

	{
		System.out.println("Instance block from AccessModifiers01");
	}

//	private AccessModifiers01(){
//		System.out.println("no arg constructor called with private scope");
//	}

//	AccessModifiers01(){
//		System.out.println("no arg constructor called from default scope");
//	}

	public AccessModifiers01() {
		System.out.println("no arg constructor called from default scope");
	}

	// private data members
	private int id1 = 9;
	private String name1 = "srikanth";

	private void method1() {
		System.out.println("method1 called");
	}

// default data members
	int id2 = 10;
	String name2 = "Rohit sharma";

	void method2() {
		System.out.println("method2 called");
	}

//	public data members
	public int id3 = 18;
	public String name3 = "virat kohli";

	public void method3() {
		System.out.println("method3 called");
	}
	
//	protected data members
	protected int id4 = 77;
	protected String name4 = "GILL";

	protected void method4() {
		System.out.println("method4 called");
	}	

	public static void main(String[] args) {
		System.out.println("main method started");
//	Accesssing the private data members within the class	only. 
//	outside of the package is not possible even through class & constructor is public	
		AccessModifiers01 am = new AccessModifiers01();
		System.out.println(am.id1);
		System.out.println(am.name1);
		am.method1();
		
		System.out.println("---------------");
//		Accesssing the default data members within the class	
		System.out.println(am.id2);
		System.out.println(am.name2);
		am.method2();
		
		System.out.println("---------------");
//		Accesssing the public data members through out the project	
		System.out.println(am.id3);
		System.out.println(am.name3);
		am.method3();

		System.out.println("---------------");
//		Accesssing the protected data members through out the project	
		System.out.println(am.id4);
		System.out.println(am.name4);
		am.method4();

	}

	private class TestIn1 {

	}

}
