package com.lang.logical;

import java.util.Scanner;
//0 1 1 2 3 5 8 13 .....
public class FibonacciSeries {
	
	void fiboseries(int numb) {
		int first = 0;
		int second = 1;
		int next ;
		System.out.println(first);
		for (int i = 0 ; i < numb ; i++) {
			
			System.out.println(second);
			next = first + second ;
			first = second;
			second = next;
			
		}
		
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter no of terms you want :");
		int numb = sc.nextInt();
		FibonacciSeries obj = new FibonacciSeries();
		obj.fiboseries(numb);
		

	}
	

}
