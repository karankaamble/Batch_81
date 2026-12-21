package com.Lang.logical;

import java.util.Scanner;

public class MovieTicketPricing {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your age :");
		int age = sc.nextInt();
		
		if(age > 0 && age <= 12)
			System.out.println("Ticket Price is 100");
		
		else if (age >= 13 && age <= 59)
			System.out.println("Ticket Price is 200");
		
		else if (age >= 60 && age < 100)
			System.out.println("Ticket Price is 300");
		
		else
			System.out.println("Invalid Age");
			
	}

}
