package com.oops.encapsulation;

public class Employee {
	
	 private int id;
	 private String name;
	 private double salary;
	
	public void setId(int id){
		this.id=id;
	}
	public int getId(){
		return id;
	}
	
	public void setName(String name) {
		this.name=name;
	}
	public String getName() {
		return name;
	}
	
	public void setSalary(double salary) {
		if(salary>0) {
		this.salary=salary;
	} else {
		System.out.println("invalid salary");
	}
		}
	public double getSalary() {
		return salary;
	}

}
