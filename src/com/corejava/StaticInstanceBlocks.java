package com.corejava;

public class StaticInstanceBlocks {
	
	static 	String a="new static";
	
	static {
		System.out.println(a);
		System.out.println("static block loading");
		StaticInstanceBlocks sib=new StaticInstanceBlocks();
		
	}
	
	{
		System.out.println("Instance block loading");
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//System.out.println(a);
		System.out.println("main method loading");
		StaticInstanceBlocks sib = new StaticInstanceBlocks();
		
		}

}
