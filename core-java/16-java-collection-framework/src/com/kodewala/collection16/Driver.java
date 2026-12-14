package com.kodewala.collection16;

import java.util.Map;
import java.util.TreeMap;

public class Driver {
	public static void main(String[] args) {
//		creating Employee objects
		Employee emp1 = new Employee("EMP104", "Rajesh", "Engineering", "852544560");
		Employee emp2 = new Employee("EMP101", "Shovan", "HR", "74108529632");
		Employee emp3 = new Employee("EMP106", "Soumya", "Finance", "9638527418");
		Employee emp4 = new Employee("EMP102", "Sachin", "Marketing", "7894561239");
		Employee emp5 = new Employee("EMP105", "Ranit", "Engineering", "3258498765");
		Employee emp6 = new Employee("EMP103", "Aman", "Operations", "85274109635");
		Employee emp7 = new Employee("EMP107", "Rajesh", "Engineering", "174156560");
		
//		creating Map<Employee> to store the objects with values, values are based on working mode
		Map<Employee, String> empMap = new TreeMap<>();
		empMap.put(emp1, "WFH");
		empMap.put(emp2, "From Office");
		
		empMap.put(emp3, "Remote");
		empMap.put(emp5, "WFH");
		empMap.put(emp4, "Remote");
		empMap.put(emp6, "From Office");
		empMap.put(emp7, "WFH");
		
		System.out.println(empMap);

		
	}
}
