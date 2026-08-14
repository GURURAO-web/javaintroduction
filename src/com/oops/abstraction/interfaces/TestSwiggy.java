package com.oops.abstraction.interfaces;

import java.util.Scanner;

public class TestSwiggy {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter distance  ");
		double distance =sc.nextDouble();
		Swiggy  s;
		s=new BikeDelivery();
		s.calculateDeliveryCharge(distance);
		
		s=new CarDelivery();
		s.calculateDeliveryCharge(distance);
	}

}
