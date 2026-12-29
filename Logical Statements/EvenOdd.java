package com.lang.logical;

import java.util.Scanner;

public class EvenOdd {
	
	void even(int e) {
		for(int i =1 ; i <= e; i++) {
			if (i % 2 == 0) {
				System.out.println("Even :"+i);
			}
			
		}
	}
	
	void odd(int o) {
		for(int i =1 ; i <= o; i++) {
			if (i % 2 == 1) {
				System.out.println("Odd :"+i);
			}
			
		}
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number :");
		int numb = sc.nextInt();
		EvenOdd obj = new EvenOdd();
		obj.even(numb);
		obj.odd(numb);
		


	}

}
