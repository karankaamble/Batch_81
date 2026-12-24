package com.Lang.logical;

import java.util.Scanner;

public class Restaurent {

	public static void main(String[] args) {
		System.out.println("Welcome to Karan Food Court");
		System.out.println("\n*****Menu*****");
		String ynm = "";
		int total = 0;
		do {
			
			System.out.println("\n1. Veg Main Course\n2. Non-Veg Main Course\n3. Veg Biryani\n4. Non-Veg Biryani\n5. Starters\n6. Desserts & Beverages");
			System.out.println("Enter Your Category :");
			Scanner sc = new Scanner(System.in);
			String choice = sc.nextLine().toLowerCase();
			String yn = "";
			switch(choice) {
			
			case "1", "veg main course"->{
				
				
				do {
					
					System.out.println("Enter food item code :");
					String item = sc.nextLine().toLowerCase();
					
					switch(item) {
					case "pbm" ->{
						System.out.println("Item : Paneer Butter Masala");
						System.out.println("Price : ₹ 250");
						System.out.println("Enter the quantity :");
						int quantity = sc.nextInt();
						sc.nextLine();
						total += 250 * quantity;
						System.out.println("Total Price :" + total);
						}
					
					case "dm" ->{
						System.out.println("Item : Dal Makhani");
					    System.out.println("Price : ₹ 220");
					    System.out.println("Enter the quantity :");
					    int quantity = sc.nextInt();
					    sc.nextLine();
					    total += 220 * quantity;
					    System.out.println("Total Price :" + total);	
					}
					
					case "pa" ->{
						System.out.println("Item : Paneer Angara");
					    System.out.println("Price : ₹ 280");
					    System.out.println("Enter the quantity :");
					    int quantity = sc.nextInt();
					    sc.nextLine();
					    total += 280 * quantity;
					    System.out.println("Total Price :" + total);
					}
					default -> System.out.println("Invalid Food Item Code!");
					}
					
					System.out.println("Do you want to continue with another item :");
					yn = sc.nextLine().toLowerCase();
					
				}while(yn.equals("y"));
					
				}

			
			case "2", "nonveg main course" ->{
			

			    do {
			        System.out.println("Enter food item code :");
			        String item = sc.nextLine().toLowerCase();
			        switch(item) {

			        case "bc" -> {
			            System.out.println("Item : Butter Chicken");
			            System.out.println("Price : ₹ 320");
			            System.out.println("Enter the quantity :");
			            int quantity = sc.nextInt();
			            sc.nextLine();
			            total += 320 * quantity;
			            System.out.println("Total Price :" + total);
			        }

			        case "cm" -> {
			            System.out.println("Item : Chicken Masala");
			            System.out.println("Price : ₹ 280");
			            System.out.println("Enter the quantity :");
			            int quantity = sc.nextInt();
			            sc.nextLine();
			            total += 280 * quantity;
			            System.out.println("Total Price :" + total);
			        }

			        case "mc" -> {
			            System.out.println("Item : Mutton Curry");
			            System.out.println("Price : ₹ 380");
			            System.out.println("Enter the quantity :");
			            int quantity = sc.nextInt();
			            sc.nextLine();
			            total += 380 * quantity;
			            System.out.println("Total Price :" + total);
			        }

			        case "kc" -> {
			            System.out.println("Item : Kadai Chicken");
			            System.out.println("Price : ₹ 300");
			            System.out.println("Enter the quantity :");
			            int quantity = sc.nextInt();
			            sc.nextLine();
			            total += 300 * quantity;
			            System.out.println("Total Price :" + total);
			        }

			        case "bm" -> {
			            System.out.println("Item : Bhuna Mutton");
			            System.out.println("Price : ₹ 400");
			            System.out.println("Enter the quantity :");
			            int quantity = sc.nextInt();
			            sc.nextLine();
			            total += 400 * quantity;
			            System.out.println("Total Price :" + total);
			        }

			        default -> System.out.println("Invalid Food Item Code!");
			        }

			        System.out.println("Do you want to continue with another item :");
			        yn = sc.nextLine().toLowerCase();

			    } while(yn.equals("y"));
			}
			
			case "3","veg biryani" ->{
				
				

			    do {
			        System.out.println("Enter food item code :");
			        String item = sc.nextLine().toLowerCase();
			        
			        switch(item) {

			        case "vb" -> {
			            System.out.println("Item : Veg Biryani");
			            System.out.println("Price : ₹ 220");
			            System.out.println("Enter the quantity :");

			            int quantity = sc.nextInt();
			            sc.nextLine();

			            total += 220 * quantity;
			            System.out.println("Total Price :" + total);
			        }

			        case "pb" -> {
			            System.out.println("Item : Paneer Biryani");
			            System.out.println("Price : ₹ 260");
			            System.out.println("Enter the quantity :");
			            int quantity = sc.nextInt();
			            sc.nextLine();
			            total += 260 * quantity;
			            System.out.println("Total Price :" + total);
			        }

			        case "mb" -> {
			            System.out.println("Item : Mushroom Biryani");
			            System.out.println("Price : ₹ 240");
			            System.out.println("Enter the quantity :");
			            int quantity = sc.nextInt();
			            sc.nextLine();
			            total += 240 * quantity;
			            System.out.println("Total Price :" + total);
			        }

			        case "eb" -> {
			            System.out.println("Item : Eggplant Biryani");
			            System.out.println("Price : ₹ 200");
			            System.out.println("Enter the quantity :");
			            int quantity = sc.nextInt();
			            sc.nextLine();
			            total += 200 * quantity;
			            System.out.println("Total Price :" + total);
			        }

			        default -> System.out.println("Invalid Food Item Code!");
			        }

			        System.out.println("Do you want to continue with another item :");
			        yn = sc.nextLine().toLowerCase();

			    } while(yn.equals("y"));
			}
			
			case "4","non-veg biryani" ->{
				
				

			    do {
			        System.out.println("Enter food item code :");
			        String item = sc.nextLine().toLowerCase();

			        switch(item) {

			        case "cb" -> {
			            System.out.println("Item : Chicken Biryani");
			            System.out.println("Price : ₹ 280");
			            System.out.println("Enter the quantity :");
			            int quantity = sc.nextInt();
			            sc.nextLine();
			            total += 280 * quantity;
			            System.out.println("Total Price :" + total);
			        }

			        case "mby" -> {
			            System.out.println("Item : Mutton Biryani");
			            System.out.println("Price : ₹ 350");
			            System.out.println("Enter the quantity :");
			            int quantity = sc.nextInt();
			            sc.nextLine();
			            total += 350 * quantity;
			            System.out.println("Total Price :" + total);
			        }

			        case "egb" -> {
			            System.out.println("Item : Egg Biryani");
			            System.out.println("Price : ₹ 200");
			            System.out.println("Enter the quantity :");
			            int quantity = sc.nextInt();
			            sc.nextLine();
			            total += 200 * quantity;
			            System.out.println("Total Price :" + total);
			        }

			        case "tkb" -> {
			            System.out.println("Item : Chicken Tikka Biryani");
			            System.out.println("Price : ₹ 320");
			            System.out.println("Enter the quantity :");
			            int quantity = sc.nextInt();
			            sc.nextLine();
			            total += 320 * quantity;
			            System.out.println("Total Price :" + total);
			        }

			        default -> System.out.println("Invalid Food Item Code!");
			        }

			        System.out.println("Do you want to continue with another item :");
			        yn = sc.nextLine().toLowerCase();

			    } while(yn.equals("y"));
				
			}
			
			case "5","starters" ->{
				
				

			    do {
			        System.out.println("Enter food item code :");
			        String item = sc.nextLine().toLowerCase();

			        switch(item) {

			        case "pt" -> {
			            System.out.println("Item : Paneer Tikka");
			            System.out.println("Price : ₹ 240");
			            System.out.println("Enter the quantity :");
			            int quantity = sc.nextInt();
			            sc.nextLine();
			            total += 240 * quantity;
			            System.out.println("Total Price :" + total);
			        }

			        case "hk" -> {
			            System.out.println("Item : Hara Bhara Kebab");
			            System.out.println("Price : ₹ 180");
			            System.out.println("Enter the quantity :");

			            int quantity = sc.nextInt();
			            sc.nextLine();

			            total += 180 * quantity;
			            System.out.println("Total Price :" + total);
			        }

			        case "mcn" -> {
			            System.out.println("Item : Mushroom Chilli");
			            System.out.println("Price : ₹ 210");
			            System.out.println("Enter the quantity :");

			            int quantity = sc.nextInt();
			            sc.nextLine();

			            total += 210 * quantity;
			            System.out.println("Total Price :" + total);
			        }

			        case "vp" -> {
			            System.out.println("Item : Veg Pakoda");
			            System.out.println("Price : ₹ 150");
			            System.out.println("Enter the quantity :");

			            int quantity = sc.nextInt();
			            sc.nextLine();

			            total += 150 * quantity;
			            System.out.println("Total Price :" + total);
			        }

			        default -> System.out.println("Invalid Food Item Code!");
			        }

			        System.out.println("Do you want to continue with another item :");
			        yn = sc.nextLine().toLowerCase();

			    } while(yn.equals("y"));

				
			}
			
			case "6","desserts", "beverages","Desserts & Beverages" ->{
				
				

			    do {
			        System.out.println("Enter food item code :");
			        String item = sc.nextLine().toLowerCase();

			        switch(item) {

			        case "ct" -> {
			            System.out.println("Item : Chicken Tikka");
			            System.out.println("Price : ₹ 280");
			            System.out.println("Enter the quantity :");
			            int quantity = sc.nextInt();
			            sc.nextLine();
			            total += 280 * quantity;
			            System.out.println("Total Price :" + total);
			        }

			        case "cc" -> {
			            System.out.println("Item : Chilli Chicken");
			            System.out.println("Price : ₹ 260");
			            System.out.println("Enter the quantity :");
			            int quantity = sc.nextInt();
			            sc.nextLine();
			            total += 260 * quantity;
			            System.out.println("Total Price :" + total);
			        }

			        case "cw" -> {
			            System.out.println("Item : Chicken Wings");
			            System.out.println("Price : ₹ 240");
			            System.out.println("Enter the quantity :");
			            int quantity = sc.nextInt();
			            sc.nextLine();
			            total += 240 * quantity;
			            System.out.println("Total Price :" + total);
			        }

			        case "fc" -> {
			            System.out.println("Item : Fried Chicken");
			            System.out.println("Price : ₹ 300");
			            System.out.println("Enter the quantity :");
			            int quantity = sc.nextInt();
			            sc.nextLine();
			            total += 300 * quantity;
			            System.out.println("Total Price :" + total);
			        }

			        default -> System.out.println("Invalid Food Item Code!");
			        }

			        System.out.println("Do you want to continue with another item :");
			        yn = sc.nextLine().toLowerCase();

			    } while(yn.equals("y"));
				
			}
			}
			System.out.println("Do you want to change category :");
			ynm = sc.nextLine().toLowerCase();

			
		}while(ynm.equalsIgnoreCase("y"));
		double cgst = (total*2.5)/100;
		double sgst = (total*2.5)/100;
		double gtotal = total + cgst + sgst;
		System.out.println("            KARAN RESTAURANT"              );
		System.out.println("                 INVOICE"                  );
		System.out.println("Describtion                        Amount");
		System.out.println("------------------------------------------");
		System.out.println("Sub-Total                          "+ total);
		System.out.println("CGST (2.5%)                        "+ cgst );
		System.out.println("SGST (2.5%)                        "+ sgst );
		System.out.println("Grand-Total                        "+ gtotal);
		System.out.println("         Tankyou Visit Again ❤️"               );
		
		
}
}