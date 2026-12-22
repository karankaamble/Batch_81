package com.Lang.logical;

import java.util.Scanner;

public class FoodDelivery {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Restaurent is Close or Open");
		boolean ip = sc.nextBoolean();
		
		if (ip ) {
			System.out.println("Enter the delivery distance :");
			int dist = sc.nextInt();
			if (dist > 10) {
				System.out.println("Delivery not possible ");
			}
			else {
				System.out.println("Enter order amount :");
				double amount = sc.nextDouble();
				if (amount >= 199) {
					System.out.println("Free Delivery ");
				}
				else {
					int deliverycharge = 30;
					System.out.println("Delivery Charges are :" + deliverycharge);
					double totalamount = amount + deliverycharge;
					System.out.println(" Total amount :" + totalamount);
					
				}
			}
		}
		

	}

}
