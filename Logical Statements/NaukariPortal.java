package com.Lang.logical;

import java.util.Scanner;

public class NaukariPortal {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Your age :");
		int age = sc.nextInt();
		
		if (age >= 25 && age <=60) {
			System.out.println("Your age Criteria is matching our job profile...");
			System.out.println("Enter your graduation percentage :");
			double percentage = sc.nextDouble();
			
			if (percentage >=60) {
				System.out.println("You are Eligible for this job profile..");
				System.out.println("Do you have java programming skills : ");
				boolean javaP = sc.nextBoolean();
				
				if (javaP) {
					System.out.println("Do you have skills in sql :");
					boolean sqlP = sc.nextBoolean();
					
					if (sqlP) {
						System.out.println("You are eligibile for java developer");
						System.out.println("Are you fresher or experienced...:");
						String fresh = "Fresher";
						String exp = "Experienced";
						String inputfe = sc.next();
						
						if (inputfe.equalsIgnoreCase(fresh)) {
							System.out.println("How much salary you are expecting as a fresher");
							double sal = sc.nextDouble();
							if (sal <= 500000.00) {
								System.out.println("We will get you soon...!");
							}
							else {
								System.out.println("According to market standards we will provide 5Lpa only");
								System.out.println("If you agree with that we wil get you soon..!");
							}
						}
						else if(inputfe.equalsIgnoreCase(exp)){
							System.out.println("How many years do you have :");
							int expd = sc.nextInt();
							if(expd >= 5) {
								System.out.println("Based on your experience of" + expd +"how much salary you are expecting");
								double exsal = sc.nextDouble();
								if (exsal >=1000000.00) {
									System.out.println("We will get you soon...!");
								}
								else {
									System.out.println("According to market standards we will provide 5Lpa only");
								}
							}
							else {
								System.out.println("sorry we are looking for 5 or more than 5 years experienced employee...!");
								
							}
						}
						else {
							System.out.println("Please enter you are fresher or experienced :");
						}
						
					}
					else {
						System.out.println("good to know that you have knowledge in java but you have to learn sql also");
					}
				}
				else {
					System.out.println("You need to learn programming  languages you are Rejected");
					
				}
				
			}
			else {
				System.out.println("Rejected : Percentage ont Matched");
			}
		}
		else {
			System.out.println("Rejected : age not Matching");
		}
		sc.close();

	}

}
