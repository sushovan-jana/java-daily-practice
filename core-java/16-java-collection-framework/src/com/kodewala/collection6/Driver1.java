package com.kodewala.collection6;

import java.util.HashSet;

public class Driver1 {
	public static void main(String[] args) {
		Employee emp1 = new Employee("Rahul", "Sharma", "9876543210");
		Employee emp2 = new Employee("Priya", "Nair", "9123456780");
		Employee emp3 = new Employee("Amit", "Verma", "9988776655");
		Employee emp4 = new Employee("Rahul", "Sharma", "9876543210");
		Employee emp5 = new Employee("Sneha", "Patel", "9820123456");
		Employee emp6 = new Employee("Vikram", "Singh", "9765432109");
		Employee emp7 = new Employee("Priya", "Nair", "9123456780");
		
		HashSet<Employee> employees = new HashSet<>();
		employees.add(emp1);
		employees.add(emp2);
		employees.add(emp3);
		employees.add(emp4);
		employees.add(emp5);
		employees.add(emp6);
		employees.add(emp7);
		
		System.out.println(" HashSet size : -> " + employees.size());

		

	}
}
