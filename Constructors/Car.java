package com.Lang.Constructor;

public class Car {
	String brand;
	String model;
	long year;
	
	
	public Car(String brand, String model, long year) {
		this.brand = brand;
		this.model = model;
		this.year = year;
		System.out.println("Brand of the Car :" + brand);
		System.out.println("Model of the Car :" + model);
		System.out.println("Year of the Car :" + year);

	}
	

	public Car(String brand, String model) {
		this(brand,model,2026);
		System.out.println("Brand of the Car :" + brand);
		System.out.println("Model of the Car :" + model);
		System.out.println("Year of the Car :" + year);
	}


	public static void main(String[] args) {
		Car c1 = new Car("Maruthi","Swift",2025);
	

	}

}
