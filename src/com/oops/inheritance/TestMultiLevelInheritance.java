package com.oops.inheritance;

public class TestMultiLevelInheritance {

	public static void main(String[] args) {
		
		GrandChild gc=new GrandChild();
		
		gc.name="guru";
		gc.age=23;
		gc.id=121;
		gc.salary=25000;
		gc.dept="jfs";
		
		gc.display();
	}

}
