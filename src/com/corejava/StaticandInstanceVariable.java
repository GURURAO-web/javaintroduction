package com.corejava;

public class StaticandInstanceVariable {
	// Declaration of instance and static variables

	// instance
	int jno;
	String name;

	// static
	static int countryid;
	static String countryname;

	public static void main(String[] args) {

		// Initialization of instance and static values
		// static
		countryid = 91;
		countryname = "INDIA";
		System.out.println("***object1***");
		System.out.println("countryid : " + countryid);
		System.out.println("countryname : " + countryname);
		//object1
		StaticandInstanceVariable si = new StaticandInstanceVariable();
		// instance
		si.jno = 15;
		si.name = "Rohit";

		System.out.println("jersyno : " + si.jno);
		System.out.println("player name : " + si.name);
		
		//object2
		StaticandInstanceVariable vk = new StaticandInstanceVariable();
		vk.jno=18;
		vk.name="virat";
		System.out.println("***object2***");
		System.out.println("countryid : " + countryid);
		System.out.println("countryname : " + countryname);
		System.out.println("jersyno : " + vk.jno);
		System.out.println("player name : " + vk.name);
		
		//object3
		StaticandInstanceVariable rj = new StaticandInstanceVariable();
		rj.jno=8;
		rj.name="ravindra jadeja";
		//after assigning new values to the static variables, it start print new values without changing old values
		countryid=100;
		countryname="BHARAT";
		System.out.println("***object3***");
		System.out.println("countryid : " + countryid);
		System.out.println("countryname : " + countryname);
		System.out.println("jersyno : " + rj.jno);
		System.out.println("player name : " + rj.name);		
		
		//object4
		StaticandInstanceVariable msd = new StaticandInstanceVariable();
		msd.jno=7;
		msd.name="Mahendra sing dhoni";
		countryid=100;
		countryname="BHARAT";
		System.out.println("***object4***");
		System.out.println("countryid : " + countryid);
		System.out.println("countryname : " + countryname);
		System.out.println("jersyno : " + msd.jno);
		System.out.println("player name : " + msd.name);	
	}

}
