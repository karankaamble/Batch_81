package com.Lang;
import java.util.Scanner;


public class SwapDemo2 {
	
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		
		System.out.println("Enter A Value :");
		int a = sc.nextInt();
		
		System.out.println("Enter B Value :");
		int b = sc.nextInt();
		
		a = a | b;
		b = a ^ b;
		a = a ^ b;
		
		System.out.println("After Swap A is :" + a);
		System.out.println("After Swap B is :" + b);

	}

}
