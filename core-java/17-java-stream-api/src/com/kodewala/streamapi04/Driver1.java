package com.kodewala.streamapi04;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Driver1 {
	public static void main(String[] args) {
		/*
		 * Divide data in two part -> 
		 * The first part city starting with 'M'
		 * Second part is remaining cities.
		 */
		List<String> cities = Arrays.asList("Blr", "Pune", "Chennai", "Blr", "Kolkata", "Noida", "Bhubaneswar",
				"Mumbai", "Delhi", "Hyderabad", "Ahmedabad", "Jaipur", "Kochi", "Chandigarh", "Lucknow", "Pune",
				"Indore", "Bhopal", "Patna", "Ranchi", "Guwahati", "Surat", "Vadodara", "Nagpur", "Coimbatore",
				"Kolkata", "Madurai", "Visakhapatnam", "Vijayawada", "Thiruvananthapuram", "Mysuru", "Mangaluru",
				"Hubballi", "Nashik", "Aurangabad", "Thane", "Mumbai", "Gurugram", "Faridabad", "Ghaziabad", "Dehradun",
				"Shimla", "Amritsar", "Ludhiana", "Varanasi", "Prayagraj", "Kanpur", "Agra", "Raipur", "Cuttack");
		
		/*
		 * partitioningBy() will divide data in two part 
		 * one for the predicate to be true 
		 * and one for false
		 */
		Map<Boolean, List<String>> collectedResult = cities.stream().collect(Collectors.partitioningBy(w -> w.startsWith("M")));
		System.out.println(collectedResult);

		
	}
}
