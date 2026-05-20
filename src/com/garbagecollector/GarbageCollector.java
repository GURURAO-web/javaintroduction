package com.garbagecollector;

public class GarbageCollector {

	String name="guru";
	
	//to create finalize, write finalize then click cntrl + space.
	@Override
	protected void finalize() throws Throwable {
		System.out.println("Object destroyed");
	}
	
	
	void display() {
		GarbageCollector e =new GarbageCollector();
	}
			
	public static void main(String[] args) {
		System.out.println("main method started");
		GarbageCollector a=new GarbageCollector();
		GarbageCollector b=new GarbageCollector();
		GarbageCollector c=new GarbageCollector();
		GarbageCollector d=new GarbageCollector();
		
		//nullifying the object
		a=null;
		
		//re-assigning the object
		b=d;
		
		
		c.display();
		
	
		System.out.println("main method ended");
		System.gc();
		
		
	}

}
