package com.kodewala.streamapi03;

import java.util.ArrayList;
import java.util.List;

/*
 * find the first highest salary from your employee object
 */
public class Driver3 {
	public static void main(String[] args) {
        Employee emp1 = new Employee("Aarav", "EMP101", 65000);
        Employee emp2 = new Employee("Priyansh", "EMP102", 72000);
        Employee emp3 = new Employee("Rohan", "EMP103", 508000);
        Employee emp4 = new Employee("Sneha", "EMP104", 85000);
        Employee emp5 = new Employee("Vikram", "EMP105", 90000);

        List<Employee> employeeList = new ArrayList<>();
        employeeList.add(emp1);
        employeeList.add(emp2);
        employeeList.add(emp3);
        employeeList.add(emp4);
        employeeList.add(emp5);
        
        employeeList.stream()
        		.sorted((e1, e2) -> e2.getSalary() - e1.getSalary())
        		.distinct()
        		.skip(1)
        		.limit(1)
        		.forEach(e -> System.out.println(e.getName() + " -- " + e.getSalary()));
        
       

	}
}
