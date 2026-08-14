package com.oops.inheritance;

public class HomeLoan extends Loan{
	
	void homeloanonDocinfo() {
		System.out.println("personal loan documents have been received successfully!");
	}
	
	public static void main(String[] args) {
		System.out.println("welcome to vcube Home Loan Banking Loan!!");

		HomeLoan pl = new HomeLoan();
		
		boolean isValidPhone = pl.isValidPhone();
		boolean isAadharValid=pl.isAadharValid();
		boolean isPanValid = pl.isPanValid();
		

		if (isValidPhone && isAadharValid && isPanValid) {
			
			String name = pl.getCustomerName();
			System.out.println("welcome to vcube banking Mr: " + name);
			double salary = pl.getCustomerSalaryInfo();
			double cibil = pl.cibilInfo();
			int age = pl.getCustomerAge();
			
			if (salary >= 600000.00 && (age >= 20 && age <= 45) && (cibil >= 300 && cibil <= 900)) {
				System.out.println("Congratulations !! you are eligible for Home loan !!");
				System.out.println("Your rate of interest is : " + pl.getROI());
			} else {
				System.out.println("focus on carrier to get loan !!");
			}
		} else {
			System.out.println("Invalid details !!");
		}
	}

	
}
