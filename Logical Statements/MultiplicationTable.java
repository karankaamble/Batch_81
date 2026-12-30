package com.lang.logical;

import java.util.Scanner;

public class MultiplicationTable {

	void main() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number :");
		int numb = sc.nextInt();
		multiplicationtab(numb);
		
		
	}
	
	void multiplicationtab(int numb) {
		int mul = 1;
		for (int i = 1 ; i <=10 ;i++) {
			mul = numb * i;
			System.out.println(numb + "x" + i + "=" + mul);
			
		}
		
	}

}
