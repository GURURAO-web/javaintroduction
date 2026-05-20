package com.garbagecollector;

public class Collector {
	
	String name="guru";
	
	@Override
	protected void finalize() throws Throwable {
		System.out.println("object destroyed");
	}
	public static void main(String[] args) {
		
		//Anonymous object
				System.out.println(new GarbageCollector().name);
				System.gc();
	}

}
