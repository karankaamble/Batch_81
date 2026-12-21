package com.Lang.logical;

import java.util.Scanner;

public class OddEven {

	public static void main(String[] args) {
		char choice;
		
		do {
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter any value :");
			int a = sc.nextInt();
			if (a % 2 == 0)
				System.out.println("Even");
			else
				System.out.println("Odd");
			
			System.out.println("Do you want to continue say (Y/N)");
			choice = sc.next().charAt(0);
		}while(choice == 'Y' || choice == 'y' );

	}

}
