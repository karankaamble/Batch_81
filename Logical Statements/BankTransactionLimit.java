package com.Lang.logical;

import java.util.Scanner;

public class BankTransactionLimit {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your Withdraw amount multiple of 100 :");
		double tamount = sc.nextDouble();
		
		if (tamount <= 0) {
			System.out.println("Enter valid amount");
		}
		else if (tamount > 20000.00) {
			System.out.println("Daily Limit Excausted");
		}
		else if (tamount % 100 == 0) {
			System.out.println("Transaction successfull");
		}
		else {
			System.out.println("Entered amount is :" + tamount);
			System.out.println("Invalid Domination");
		
		}
		

	}

}
