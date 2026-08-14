package com.oops.inheritance;

import java.util.Scanner;

interface FoodItem {
    double calculateBill();
}

class Pizza implements FoodItem {
    private double basePrice;
    private double toppingCharge;

    Pizza(double basePrice, double toppingCharge) {
        this.basePrice = basePrice;
        this.toppingCharge = toppingCharge;
    }

    public double calculateBill() {
        return basePrice + toppingCharge;
    }
}

class Burger implements FoodItem {
    private double basePrice;
    private double packagingCharge;

    Burger(double basePrice, double packagingCharge) {
        this.basePrice = basePrice;
        this.packagingCharge = packagingCharge;
    }

    public double calculateBill() {
        return basePrice + packagingCharge;
    }
}

class Biryani implements FoodItem {
    private double basePrice;
    private double gst;

    Biryani(double basePrice, double gst) {
        this.basePrice = basePrice;
        this.gst = gst;
    }

    public double calculateBill() {
        return basePrice + (basePrice * gst / 100);
    }
}

public class FoodBilling {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Pizza");
        System.out.println("2. Burger");
        System.out.println("3. Biryani");
        System.out.print("Enter Choice: ");

        int choice = sc.nextInt();

        FoodItem item = null;

        switch (choice) {

            case 1:
                System.out.print("Enter Pizza Price: ");
                double pPrice = sc.nextDouble();

                System.out.print("Enter Topping Charge: ");
                double topping = sc.nextDouble();

                item = new Pizza(pPrice, topping);
                break;

            case 2:
                System.out.print("Enter Burger Price: ");
                double bPrice = sc.nextDouble();

                System.out.print("Enter Packaging Charge: ");
                double pack = sc.nextDouble();

                item = new Burger(bPrice, pack);
                break;

            case 3:
                System.out.print("Enter Biryani Price: ");
                double birPrice = sc.nextDouble();

                System.out.print("Enter GST %: ");
                double gst = sc.nextDouble();

                item = new Biryani(birPrice, gst);
                break;

            default:
                System.out.println("Invalid Choice");
                System.exit(0);
        }

        System.out.println("Final Bill = ₹" + item.calculateBill());

        sc.close();
    }
}