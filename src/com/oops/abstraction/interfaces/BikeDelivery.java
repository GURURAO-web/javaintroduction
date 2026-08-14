package com.oops.abstraction.interfaces;

public class BikeDelivery extends Swiggy{
//	if we use constrctor and method with same variabe to get the data it will store to times but we are using only one.
//	double distance;
//
//	BikeDelivery(double distance){
//		this.distance=distance;
//	}
	@Override
	double calculateDeliveryCharge(double distance) {
		System.out.println("Bike delivery :");
		double result=distance * 10;
		System.out.println(result);
		return result;
	}

}
