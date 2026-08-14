package com.oops.encapsulation;

public class Person {
	
	//private data
	private int pid;
	private String pname;
	private int page;
	
	// this is tostring method override from object class
	@Override
	public String toString() {
		return "Person Info : [ Person Id : " + pid + ", Person name : " + pname + ", Peron Age :" + page + "]";
					
	}
	
	// no arg constructor
	public Person(){
		System.out.println("no arg constructor called");
	}
	
//	all arg constructor
	public Person(int pid, String pname, int page) {
		super();
		this.pid = pid;
		this.pname = pname;
		this.page = page;
	}

// setters & getters
	public int getPid() {
		return pid;
	}

	public void setPid(int pid) {
		this.pid = pid;
	}

	public String getPname() {
		return pname;
	}

	public void setPname(String pname) {
		this.pname = pname;
	}

	public int getPage() {
		return page;
	}

	public void setPage(int page) {
		this.page = page;
	}

}
