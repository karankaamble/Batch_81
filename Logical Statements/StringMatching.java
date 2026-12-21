package com.Lang.logical;

import java.util.Scanner;

public class StringMatching {
	static char choice;

	public static void main(String[] args) {

		do {
		String input1 = "Java123";
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter 2nd input string :");
		String input2 = sc.nextLine();
		System.out.println(input1.equalsIgnoreCase(input2));
		
		System.out.println("Do you want to Continue say (Y/N)");
		 choice = sc.next().charAt(0);
		
		}while(choice == 'Y' || choice == 'y');
		

	}

}
