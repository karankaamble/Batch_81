package com.Lang.Constructor;

import java.util.Scanner;

public class BankAccount {
	String accHolderName;
	long accNumber;
	double balance;
	
	

	public BankAccount(String accHolderName, long accNumber, double balance) {
		this.accHolderName = accHolderName;
		this.accNumber = accNumber;
		this.balance = balance;
	}

	public void checkBalance() {
		System.out.println("Balance is :" + balance);
	}
	
	public double deposit() {
		System.out.println("Enter deposit amount :");
		Scanner sc = new Scanner(System.in);
		double amount = sc.nextDouble();
		if (amount > 0) {
			balance = balance + amount;
		}
		else {
			System.out.println("Invalid Amount");
		}
		checkBalance();
		return amount;
	
	}
	
	
	public double withdraw() {
		System.out.println("Enter withdraw amount :");
		Scanner sc = new Scanner(System.in);
		double amount = sc.nextDouble();
		if (amount > 0 && amount <= balance) {
			balance = balance - amount;
		}
		else if(amount < 0){
			System.out.println("Insufficient Balance");
		}
		else {
			System.out.println("Invalid Amount");
		}
		checkBalance();
		return amount;
		
	}
	
	
	public void display() {
		System.out.println("Account Holder Name :" + accHolderName);
		System.out.println("Account Numnber :" + accNumber);
		System.out.println("Total Balance :" + balance);
	}


	public static void main(String[] args) {
		BankAccount b1 = new BankAccount("Karan Kaamble",9348940259L,50000);
		b1.display();
		b1.deposit();
		b1.withdraw();
		b1.display();

	}

}
