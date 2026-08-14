package com.oops.abstraction;

public class PersonalLoan extends LoanImpl{

	@Override
	String hello(){
		return "hello personal loan";
	}
	
	void personalloanonDocinfo() {
		System.out.println("personal loan documents have been received successfully!");
	}
	
	public static void main(String[] args) {
		System.out.println("welcome to vcube Banking Loan!!");

		
// Scenario 1: Child object vs Child reference
//		by using child object and child reference we can call both
//		child class functionalities as well as parent class functionalities.
		PersonalLoan pl = new PersonalLoan();
		
//	Scenario 2: parent object vs parent reference
//		by using parent object and parent reference we can call
//		only parent class functionalities
		LoanImpl l1=new LoanImpl();
		
// Scenario 3 : 	child object vs parent reference
// Q) can we store child	 object into parent reference..? yes
//		by using child and parent reference we can
//		only parent class functionalities but not child functionnalities.
		
//		what is upcasting or what is Dynamic Method Dispatching..?
//		UpCasting means, Storing child object into parent.
//		Generally, By using child Object & parent Reference we can only use parent class functionalities
//		But, when we override the method from parent to child even through it's point to parent reference
//		the method is executing from child at runtime is the process DMD(Abstraction).
		LoanImpl l2=new PersonalLoan();
		System.out.println(l2.hello());
		
//		Scenario 4: parent object vs child reference
//		what are the methods we can call?
//		PersonalLoan pl=new Loan();
		
		PersonalLoan pl2=(PersonalLoan) new LoanImpl();
		pl2.personalloanonDocinfo();
		pl2.cibilInfo();
		
		
		boolean isValidPhone = pl.isValidPhone();
		boolean isAadharValid=pl.isAadharValid();
		boolean isPanValid = pl.isPanValid();
		

		if (isValidPhone && isAadharValid && isPanValid) {
			String name = pl.getCustomerName();
			System.out.println("welcome to vcube banking Mr: " + name);
			double salary = pl.getCustomerSalaryInfo();
			double cibil = pl.cibilInfo();
			int age = pl.getCustomerAge();
			
			if (salary >= 800000.00 && (age >= 20 && age <= 60) && (cibil >= 300 && cibil <= 900)) {
				System.out.println("Congratulations !! you are eligible for personal loan !!");
				System.out.println("Your rate of interest is : " + pl.getROI());
			} else {
				System.out.println("focus on carrier to get loan !!");
			}
		} else {
			System.out.println("Invalid details !!");
		}
	}

}
