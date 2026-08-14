package com.arithemticOperators;

//COMPARISION OPERATORS
//== , != , < , <= , > , >=
// comparision operators will give you resulted values like boolean expressions.

public class ComparisionOperator {

	public static void main(String[] args) {
		int a=20;
		int b=40;
		int c=20;
		
		System.out.println(a==b);
		System.out.println(a==c);
		
		System.out.println(a != c);
		System.out.println(a !=b);
		
		System.out.println(a < b);
		System.out.println(a <= b);
		
		System.out.println(a>b);
		System.out.println(a>=c);
		
		char c1= 'A';
		char c2= 'A';
		System.out.println(c1==c2);
		
//	== operator checks address of the object but not values where String is a pre - defined class or object in java.
		String s= "guru";//String literals are stored in SCP
		String s1 = new String("guru");// String Object stored in Heap Area
		String s2= "guru";
		System.out.println(s==s1);
		System.out.println(s.equals(s1));//password checking in real-time
		System.out.println(s.equalsIgnoreCase(s1));//username checking in real time
	}

}
