package com.kodewala.collection8;

import java.util.HashSet;
import java.util.Set;

class Employee {
	String name;

	public Employee(String name) {
		super();
		this.name = name;
	}
	
	@Override
	public boolean equals(Object anotherObject) {
		System.out.println("Employee.equals()----------");
		Employee e2 = (Employee) anotherObject; // anotherObject = Employee
		boolean result = this.name.equals(e2.name);
		return result;
	}
	
	
	
}
public class Driver2 {
	public static void main(String[] args) {
		/*
		 * Are those objects meaningfully same ?
		 */
		Employee e1 = new Employee("Rakeeb");
		Employee e2 = new Employee("Rakeeb");
		System.out.println(e1.equals(e2)); // false -> because we don't have override equals() method
		System.out.println(e1.hashCode());
		System.out.println(e2.hashCode());

		Set<Employee> set = new HashSet<>();
		set.add(e1);
		set.add(e2);
		
	}
}
