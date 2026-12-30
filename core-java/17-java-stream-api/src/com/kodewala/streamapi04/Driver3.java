package com.kodewala.streamapi04;

import java.util.Arrays;
import java.util.List;

public class Driver3 {
	public static void main(String[] args) {
		List<String> cities = Arrays.asList("Blr", "Pune", "Chennai", "Blr", "Kolkata", "Noida", "Bhubaneswar",
				"Mumbai", "Delhi", "Hyderabad", "Ahmedabad", "Jaipur", "Kochi", "Chandigarh", "Lucknow", "Pune",
				"Indore", "Bhopal", "Patna", "Ranchi", "Guwahati", "Surat", "Vadodara", "Nagpur", "Coimbatore",
				"Kolkata", "Madurai", "Visakhapatnam", "Vijayawada", "Thiruvananthapuram", "Mysuru", "Mangaluru",
				"Hubballi", "Nashik", "Aurangabad", "Thane", "Mumbai", "Gurugram", "Faridabad", "Ghaziabad", "Dehradun",
				"Shimla", "Amritsar", "Ludhiana", "Varanasi", "Prayagraj", "Kanpur", "Agra", "Raipur", "Cuttack");

		/*
		 * Find out cities start with "M"
		 */
//		cities.stream().filter(c -> c.startsWith("M")).forEach(System.out::println);

		/*
		 * Convert all the element to uppercase It is single threaded
		 */
		cities.stream().map(c -> c.toUpperCase()).forEach(c -> {
			System.out.println(c + " - " + Thread.currentThread().getName());
		});

		/*
		 * It is parallel stream
		 */
		cities.parallelStream().map(c -> c.toUpperCase()).forEach(c -> {
			System.out.println(c + " - executed by :  " + Thread.currentThread().getName());
		});

	}
}
