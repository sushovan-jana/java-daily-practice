package com.kodewala.streamapi02;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/*
 * Find the duplicates in the list of Strings.
 */
public class Driver4 {
	public static void main(String[] args) {
//		Using traditional Appraoch
		System.out.println(" Using traditional approach : ");

		List<String> cities = Arrays.asList("Bangalore", "Chennai", "Bangalore", "Hydrabad", "Bangalore", "Gurgaon", "Hydrabad", "Chennai");
		/*
		 * 1. Reading one by one elements
		 * 2. Maintaing two Set
		 * 3. One for retrieving the List
		 * 4. One for maintaing the uniqueness
		 * 
		 * Core logic : The city already added in seenList object will be skipped or will return false while iterating over the list object
		 * 				in which city / element it returns false just fetch to duplicateCities.
		 */
		Set<String> seenList = new HashSet<>();
		Set<String> duplicateCities = new HashSet<>();
		for (String str : cities) {
			boolean isAdded = seenList.add(str); // returns false if already added to set object
			/*
			 * If the result is false then that city is a duplicate element, add that element in the duplicateCities
			 */
			if (!isAdded) 
			{
				duplicateCities.add(str);
			}
		}
		
		System.out.println(duplicateCities);
		
		
		System.out.println(" Using StreamAPI concept : ");
		Set<String> set = new HashSet<>();
//		Using StreamAPI concept
		cities.stream()
			.filter(city -> !set.add(city))
			.distinct()
			.forEach(System.out::println);
		
	}
}
