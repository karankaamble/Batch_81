package com.Lang;

import java.util.Scanner;

public class SwapDemo {
	
	public static void main(String[] args) {
		
		System.out.println("Enter firsts Number :");
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		
		System.out.println("Enter second Number :");
		Scanner sc1 = new Scanner(System.in);
		int b = sc1.nextInt();
		
		System.out.println("Before Swap A is  :" + a);
		System.out.println("Before Swap B is  :" + b);
		
		
		int temp;
		temp = a;
		a = b;
		b = temp;
		
		System.out.println(" After Swap A is  :" + a);
		System.out.println(" After Swap B is  :" + b);
		
		System.out.println("**********With temp ***********");
		
		a = a + b;
		b = a - b;
		a = a - b;
		
		System.out.println("  A is  :" + a);
		System.out.println("  B is  :" + b);

		

	}

}
