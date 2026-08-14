package com.oops.abstraction;

public class UPIPayment extends Payment1{

//	if we keep public for method in abstract class, we must need to keep child method also public
//	CE: Cannot reduce the visibility of the inherited method from Payment1
	@Override
	public void makePayment(double amount) {
		System.out.println("upi payment" + amount);
	}
}
