package com.oops.encapsulation;

public class TestEmployee {

	public static void main(String[] args) {
		System.out.println("main method started");
//	Accessing the data directly from outside of the classes 	
		Employee e = new Employee();
		
		e.setId(18);
		e.setName("virat");
		e.setSalary(15000.00);
		
		System.out.println(e.getId());
		System.out.println(e.getName());
		System.out.println(e.getSalary());
		
		
//	Re-Initalizing the data, Without knowing your Employee class
//		The field Employee.id is not visible
//		e.id=18;
//		The field Employee.name is not visible
//		e.name="virat";
//		The field Employee.salary is not visible
//		e.salary=1500000.00;
		
//	Representing the data	
//		The field Employee.id is not visible
//		System.out.println(e.id);
//		The field Employee.name is not visible
//		System.out.println(e.name);
//		The field Employee.salary is not visible
//		System.out.println(e.salary);
		
		System.out.println("main method ended");
	}

}
