package com.kodewala.collection18;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Driver1 {
	public static void main(String[] args) {
		ArrayList<String> listOfStrings = new ArrayList<>();
		listOfStrings.add("BLR");
		listOfStrings.add("KK");
		listOfStrings.add("Mysore");
		
		listOfStrings.set(2, "Indore");
		listOfStrings.add("DL");
		System.out.println(listOfStrings);

		
		List<String> asList = Arrays.asList("A", "B", "C", "D", "E");
		asList.set(1, "BBB"); // We can modify existing element
//		asList.add("F"); // UnSupportedOperationException
		
		System.out.println(asList);
		
		

	}
}
