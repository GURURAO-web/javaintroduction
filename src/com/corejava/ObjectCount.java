package com.corejava;

public class ObjectCount {

	 static int count=0;
	   {
		   count++;
		
		
	}
	public static void main(String[] args) {
		
		ObjectCount v = new ObjectCount();
		ObjectCount w = new ObjectCount();
		ObjectCount x = new ObjectCount();
		ObjectCount y = new ObjectCount();
		ObjectCount z = new ObjectCount();
		System.out.println(count);
	}

	
}
