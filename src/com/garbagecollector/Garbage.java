package com.garbagecollector;

//Island of Isolation

public class Garbage {
	Garbage i;
@Override
protected void finalize() throws Throwable {
	System.out.println("object destroyed");
}
	public static void main(String[] args) {
		System.out.println("main method executed");
		
		Garbage a=new Garbage();
		Garbage b=new Garbage();
		Garbage c=new Garbage();
		
		a.i=c;
		b.i=a;
		c.i =b;
		
		a=null;
//		b=null;
//		c=null;
		
		System.gc();
	}

}
