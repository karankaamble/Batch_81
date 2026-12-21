package com.Lang.logical;

import java.util.Scanner;

public class ElectricityBill {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter units consumed :");
		int units = sc.nextInt();
		
		if (units >= 0 && units <= 100) {
			units = units * 2;
			System.out.println("Electricity Bill is :" + units);
		}
		
		else if (units >= 101 && units <= 200) {
			units = units * 3;
			System.out.println("Electricity Bill is :" + units);
		}
		
		else if (units >= 201 && units <= 300) {
			units = units * 5;
			System.out.println("Electricity Bill is :" + units);
		}
		
		else if (units > 300) {
			units = units * 7;
			System.out.println("Electricity Bill is :" + units);
		}
		
		else 
			System.out.println("Invalid Units");
		

	}

}
