package com.Lang.logical;

import java.util.Scanner;

public class CheckInteger {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		char choice;
		
		do {
		System.out.println("Enter any number except zero :");
		int input = sc.nextInt();
		
		if (input > 0)
			System.out.println("Number is Positive ");
		else
			System.out.println("Number is Negative");
		
		System.out.println("Do you want to continue say ..?(Y/N)");
		choice = sc.next().charAt(0);
	}while(choice == 'Y'|| choice == 'y');
		}
	

}
