package com.oops.abstraction.interfaces;

public class CarDelivery extends Swiggy{
	
//	double distance;
//	CarDelivery(double distance){
//		this.distance=distance;
//	}

	@Override
	double calculateDeliveryCharge(double distance) {
	System.out.println("Car delivery:");
	double result =distance * 30;
	System.out.println(result);
		return result;
	}

}
