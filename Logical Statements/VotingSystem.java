package com.Lang.logical;

import java.util.Scanner;

public class VotingSystem {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Your age :");
		int age = sc.nextInt();
		
		if (age >= 18) {
			System.out.println("You are Eligible for voting...");
		}
		
		else if (age >= 60) {
			System.out.println("You are eligible for senior citizen benifits...");
		}
		else 
			System.out.println("enter valid age");
		
		sc.close();

	}

}
