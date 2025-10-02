package com.pluralsight;

import java.util.Scanner;

public class AddressBuilder {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Ask user for all their information
        System.out.println("Enter Full name: ");
        String fullName = scanner.nextLine().trim();

        System.out.println("Billing Street: ");
        String billingStreet = scanner.nextLine().trim();

        System.out.println("Billing City: ");
        String billingCity = scanner.nextLine().trim();

        System.out.println("Billing State: ");
        String billingState = scanner.nextLine().trim();

        System.out.println("Billing Zip: ");
        String billingZip = scanner.nextLine().trim();

        System.out.println("Shipping Street: ");
        String shippingStreet = scanner.nextLine().trim();

        System.out.println("Shipping City: ");
        String shippingCity = scanner.nextLine().trim();

        System.out.println("Shipping State: ");
        String shippingState = scanner.nextLine().trim();

        System.out.println("Shipping Zip: ");
        String shippingZip = scanner.nextLine().trim();

        StringBuilder pink = new StringBuilder();

        pink.append(fullName).append("\n");
        pink.append("Billing Address: \n");
        pink.append(billingStreet).append("\n");
        pink.append(billingCity).append(",").append(billingState).append(",").append(billingZip).append("\n\n");
        pink.append("Shipping Address: \n");
        pink.append(shippingStreet).append("\n");
        pink.append(shippingCity).append(",").append(shippingState).append(" ").append(shippingZip);

        System.out.println(pink.toString());

        scanner.close();
    }
}
