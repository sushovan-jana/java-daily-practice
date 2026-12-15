package com.kodewala.collection17;

import java.util.ArrayList;
import java.util.Iterator;

public class Driver1 {
	public static void main(String[] args) {
		ArrayList<String> listOfString = new ArrayList<>();
		listOfString.add("BLR");
		listOfString.add("Howrah");
		listOfString.add("Contai");
		listOfString.add("Hyderabad");
		listOfString.add("Ahmedabad");
		listOfString.add("Silong");
		
//		Using for loop 
		System.out.println("Using traditional for loop -> ");

		for (int i = 0; i < listOfString.size(); i++) {
			System.out.println(listOfString.get(i));
		}

//		Using for each loop (enhanced for loop)
		System.out.println("Using for each loop -> ");
		for (String string : listOfString) {
			System.out.println(string);
		}
		
//		Using iterator
		Iterator<String> iterator = listOfString.iterator();
		System.out.println("Using iterator concept -> ");

		while (iterator.hasNext()) // check if next element is available or not -> forward direction
		{
			System.out.println(iterator.next()); // getting the element
		}

	}
}
