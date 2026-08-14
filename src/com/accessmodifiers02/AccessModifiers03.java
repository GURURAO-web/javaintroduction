package com.accessmodifiers02;
import com.accessmodifiers01.AccessModifiers01;
public class AccessModifiers03 extends AccessModifiers01{

	public static void main(String[] args) {
		AccessModifiers01 am=new AccessModifiers01();
		
		System.out.println(am.id3);
		System.out.println(am.name3);
		am.method3();
		System.out.println("main method started from AccessModifiers03");
		
		System.out.println("---------------");
//		Accesssing the public data members outside of the package	
		System.out.println(am.id3);
		System.out.println(am.name3);
		am.method3();

		
		System.out.println("---------------");
//		Accesssing the protected data members outside of the package	are not possible.
//		What is the difference b/w default + protected ..?
//		protected data we can acccess within the class + within the package + 
//		outside of the package of sub classes + sub class object reference only. 
		AccessModifiers03 t=new AccessModifiers03();
		System.out.println(t.id4);
		System.out.println(t.name4);
		t.method4();
	}

}
