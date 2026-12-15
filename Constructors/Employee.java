package com.Lang.Constructor;

public class Employee {
	
	int employeeID;
	String employeeName;
	double salary;
	static int counter =1;
	
	
	public Employee( String employeeName , double salary) {
		employeeID = counter++;
		this.employeeName = employeeName;
		this.salary = salary;
	}
	
	public Employee(Employee e) {
		employeeID = counter++;
		this.employeeName = e.employeeName;
		this.salary = e.salary;
	}
	
	public void display() {
		System.out.println("Employee ID :" + employeeID);
		System.out.println("Employee Name :" + employeeName);
		System.out.println("Employee Salary :" + salary);
	}

	public static void main(String[] args) {
		
		Employee e1 = new Employee( "Karan", 50000);
		e1.display();
		Employee e2 = new Employee(e1);
		e2.display();

	}

}
