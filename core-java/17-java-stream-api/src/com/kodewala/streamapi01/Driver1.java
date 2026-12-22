package com.kodewala.streamapi01;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Driver1 {
	public static void main(String[] args) {
		List<String> citites = Arrays.asList("Bangalore", "Mumbai", "Hyderabad", "Delhi", "Kolkata", "Mysore", "Ahmedabaad");
		
//		task -> find out the city name whose length is more than 7
//		intermediate : stream.map(logic) --> stream --> filter(logic) stream() --> sort(logic) --> stream()
//		intermediate operations take stream as an input and apply processing logics and return another stream
		List<String> collectedCities = citites.stream().filter(cityName -> cityName.length() > 7).collect(Collectors.toList());
		System.out.println(" Cities length more than 7 : --> " + collectedCities);
		
	}
}
