package com.Lang.logical;

import java.util.Scanner;

public class ShoppingCartDiscount {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the bill amount :");
		double cartamount = sc.nextDouble();
		
		if (cartamount<0) {
			System.out.println("Invalid amount");
		}
		
		else if (cartamount >= 5000.00) {
			System.out.println("Congratulations you have got 10% discount");
			double discount = (cartamount*10)/100;
			double finalamount = cartamount - discount;
			System.out.println("Discount :" + discount);
			System.out.println("Final Amount :" + finalamount);
			
		}
		else if (cartamount >= 2000.00) {
			System.out.println("Congratulations you have got 5% discount");
			double discount = (cartamount*5)/100;
			double finalamount = cartamount - discount;
			System.out.println("Discount :" + discount);
			System.out.println("Final Amount :" + finalamount);
			
		}
		
		else {
			System.out.println("No discount");
		}
		
		

	}

}
