package com.oops.encapsulation;

public class Emp {
	
	private int id;
	private String name;
	private double basicsalary;
	private double bonus;
	private double tax;
	
	public void setId(int id) {
		this.id=id;
	}
	public int getId() {
		return id;
	}
	
	public void setName(String name) {
		this.name=name;
	}
	public String getName() {
		return name;
	}
	
	public void setBasicsalary(double basicsalary) {
		if(basicsalary >0) {
		this.basicsalary=basicsalary;
	} else {
		System.out.println("Inavlid salary");
	}
	}
	public double getBasicsalary() {
		return basicsalary;
	}
	
	public void setBonus(double bonus) {
		if(bonus >= 0) {
		this.bonus=bonus;
		} else {
			System.out.println("Invalid bonus");
		}
	}
	public double getBonus() {
		return bonus;
	}
	
	public void setTax(double tax) {
		if(tax >=0 && tax <= 100) {
		this.tax=tax;
		} else {
			System.out.println("invalid tax");
		}
	}
	public double getTax() {
		return tax;
	}

	
	public double calgrosssalary(){
	return basicsalary+bonus;
	}

	public double calnetsalary() {
		double grosssalary=calgrosssalary();
		double taxamount =grosssalary * tax /100;
		
		return  grosssalary - taxamount;
	}
	
	void empdetails() {
		double grosssalary=calgrosssalary();
		double taxamount=grosssalary * tax /100;
		double netsalary=calnetsalary();
		
		System.out.println(id);
		System.out.println(name);
		System.out.println(basicsalary);
		System.out.println(bonus);
		System.out.println(tax);
		System.out.println(grosssalary);
		System.out.println(taxamount);
		System.out.println(netsalary);
	}
}
