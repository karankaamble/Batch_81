package com.Lang.logical;

import java.util.Scanner;

public class OnlinePaymentGateway {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the payment option UPI or CARD :");
		String upi = "UPI";
		String card = "CARD";
		String input1 = sc.next();
		
		if (upi.equalsIgnoreCase(input1)) {
			System.out.println("Enter UPI pin :");
		    long upin = 1234;
			long pin = sc.nextLong();
			if (upin == pin) {
			System.out.println("Transaction Successfull..!!");
			}
			else {
				System.out.println("Invalid UPI Pin ");
			}
		}
		else if (card.equalsIgnoreCase(input1)) {
			System.out.println("Enter CVV pin :");
		    long upin = 367;
			long pin = sc.nextLong();
			if (upin == pin) {
			System.out.println("Transaction Successfull..!!");
			}
			else {
				System.out.println("Invalid CVV Pin ");
			}
		}
		else {
			System.out.println("Invalid Payment Option...!!");
		}
		
	

	}

}
