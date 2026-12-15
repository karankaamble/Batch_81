package com.Lang.Constructor;

public class MobilePhone {
	String product_name ;
	double price;
	
	public MobilePhone(String product_name , double price) {
		this.product_name = product_name;
		this.price = price;
	}
	
	public MobilePhone(MobilePhone anotherPhone) {
		this.product_name = anotherPhone.product_name;
		this.price = price;
	}
	
	
	void display() {
		System.out.println("Name of the Product :" + product_name);
		System.out.println("Price of the Product :" + price);

	}
	

	public static void main(String[] args) {
		MobilePhone m1 = new MobilePhone("Vivo" , 20000);
		m1.display();
		System.out.println("**************************");
		MobilePhone m2 = new MobilePhone(m1);
		m1.display();

	}

}
