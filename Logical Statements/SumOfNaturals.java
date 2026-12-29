package com.lang.logical;

import java.util.Scanner;

public class SumOfNaturals {
	
	int sumOfN(int s , int e) {
		int sum =0;
		for (int i = s ; i <= e ; i++ ) {
			sum = sum + i;
		}
		return sum;
		
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter starting number :");
		int start = sc.nextInt();
		System.out.println("Enter ending number :");
		int end = sc.nextInt();
		SumOfNaturals obj = new SumOfNaturals();
		int result = obj.sumOfN(start, end);
		System.out.println("Sum of Natural Numbers :" + result);

	}

}
