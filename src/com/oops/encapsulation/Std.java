package com.oops.encapsulation;

public class Std {

	private int stdid;
	private String stdname;
	private int stdmarks;
	
	public void setStdid(int stdid) {
		this.stdid=stdid;
	}
	public int getStdid() {
		return stdid;
	}
	
	public void setStdname(String stdname) {
		this.stdname=stdname;
	}
	public String getStdname() {
		return stdname;
	}
	
	public void setStdmarks(int stdmarks) {
	if(stdmarks >0 && stdmarks <=100) {
		this.stdmarks=stdmarks;
	} else {
		System.out.println("Invalid marks");
		}
	}
	
	public int getStdmarks() {
		return stdmarks;
	}
}
