package com.kodewala.streamapi02;

import java.util.Arrays;
import java.util.List;

public class Driver2 {
	public static void main(String[] args) {
		List<String> listOfString1 = Arrays.asList("Kolkata", "Bengaluru", "Mumbai", "Kolkata", "Delhi", "Bengaluru",
				"Hyderabad", ""
						+ "Mumbai", "Chennai", "Kolkata");
		System.out.println();

		System.out.println(" Using distinct() : -> ");

//		remove the duplicate
		listOfString1.stream().distinct().forEach(city -> System.out.println(city));

		List<String> listOfString2 = Arrays.asList("Pune", "Jaipur", "Ahmedabad", "Pune", "Kochi", "Jaipur", "Lucknow",
				"Chandigarh", "Ahmedabad", "Pune");
		System.out.println();

		System.out.println(" Using limit() : -> ");

//		take only first 3 elements
		listOfString2.stream().limit(3).forEach(city -> System.out.println(city));

//		do not take first N element, N = 2
		List<String> listOfString3 = Arrays.asList("Aarav", "Priya", "Rohan", "Aarav", "Ananya", "Priya", "Vikram",
				"Neha", "Rohan", "Aarav");
		System.out.println();

		System.out.println("Using skip() : -> ");

		listOfString3.stream().skip(3).forEach(name -> System.out.println(name));
		
//		sort the elements
		List<String> listOfCharacters = Arrays.asList("Z", "B", "J", "D", "P", "U", "Q", "B");
//		default natureal sorting
		listOfCharacters.stream().sorted((in1, in2) -> in1.compareTo(in2)).forEach(l -> System.out.println(l));
		

	}
}
