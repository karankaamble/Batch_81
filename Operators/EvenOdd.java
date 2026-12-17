package com.Lang;
import java.util.Scanner;

public class EvenOdd {
	
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		
		System.out.println("Enter Any Number :");
		int num = sc.nextInt();
		
		if ((num & 1) == 0) {
			System.out.println("Number is Even");
		}
		else {
			
			System.out.println("Number is Odd");
		}

	}

}
