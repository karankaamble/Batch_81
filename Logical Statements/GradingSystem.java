package com.Lang.logical;

import java.util.Scanner;

public class GradingSystem {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your Marks between 0 to 100 :");
		int marks = sc.nextInt();
		
		if (marks >= 90 && marks <= 100) {
			System.out.println("Grade A");
		}
		else if (marks >= 80 && marks <= 89) {
			System.out.println("Grade B");
		}
		else if (marks >= 70 && marks <= 79) {
			System.out.println("Grade C");
		}
		else if (marks >= 60 && marks <= 69) {
			System.out.println("Grade E");
		}
		else if (marks <60 && marks >= 0) {
			System.out.println("Fail");
		}
		else if (marks < 0 || marks > 100) {
			System.out.println("Invalid input");
		}

	}

}
