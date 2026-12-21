package com.Lang.logical;

import java.util.Scanner;

public class LoginSystem {

	public static void main(String[] args) {
		String userName = "admin";
		String password = "Java@123";
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Username :");
		String input1 = sc.nextLine();
		
		System.out.println("Enter Password :");
		String input2 = sc.nextLine();
		
		if (input1.equals(userName) && input2.equals(password)) {
			System.out.println("Login Successfull");
		}
		
		else if ( !input1.equals(userName)) {
			System.out.println(" User Not Found");
		}

		
		else if ( ! input2.equals(password)) {
			System.out.println("Icorrect Password");
		}
		
						
				

	}

}
