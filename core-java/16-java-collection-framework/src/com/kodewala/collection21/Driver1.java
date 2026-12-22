package com.kodewala.collection21;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Driver1 {
	public static void main(String[] args) {
		List<String> listOfString = new ArrayList<>();
		listOfString.add("Bangalore");
		listOfString.add("Kolkata");
		listOfString.add("Mumbai");
		listOfString.add("Delhi");
		listOfString.add("Hyderabad");
		listOfString.add("Chennai");
		listOfString.add("Pune");
		listOfString.add("Jaipur");
		
//		processing --> business logic
		for (String city : listOfString) {
			if (city.startsWith("M")) {
				System.out.println(city);

			}
		}
		
//		java8 onwards --> Stream API
		Stream<String> streamOfString = listOfString.stream(); // converting Collection into Stream
		
//		transformed all the element to lower case
		Stream<String> transformedStream = streamOfString.map(city -> city.toLowerCase());
		
//		find the city starts with "m"
		Stream<String> filteredStream = transformedStream.filter(city -> city.startsWith("m"));
		
//		collect the value from filteredStream in a List 
		List<String> collectedValue = filteredStream.collect(Collectors.toList());
		
		System.out.println(collectedValue);

		
	}
}
