package com.Lang.logical;

import java.util.Scanner;

public class LeapYearTest {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a year :");
		int year = sc.nextInt();
		
		if (year % 4 == 0)
			System.out.println("Leap Year");
		else 
			System.out.println("Not Leap Year");

		
	}

}
