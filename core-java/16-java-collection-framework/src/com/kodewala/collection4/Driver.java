package com.kodewala.collection4;

import java.util.ArrayList;

/**
 * ArrayList : Good -> When you have requirement of random read.
 * Bad -> When frequent operation is insertion or deletion in middle
 * 
 * If we remove element at the end, T.C -> 0(1) 
 */
public class Driver {
	public static void main(String[] args) {
//		creating a container so that I can store String objects
		ArrayList<String> cities = new ArrayList<>(); // Default : 10
		cities.add("Bangalore");
		cities.add("Mysore");
		cities.add("Hydrabad");
		cities.add("Chennai");
		cities.add("AH");
		cities.add("DL");
		cities.add("Mumbai");
		cities.add("Kolkata");
		cities.add("Agra");
		cities.add("DDN");
		cities.add("Rajaji Nagar");
		
		cities.remove(3); // removing an element from 3rd index
		cities.add(5, "Something");
		
		cities.trimToSize();
		
//		getting element by index...
		cities.get(2); // it directly goes to the address and get an element...
		System.out.println("Program ended..");
		
	}
}
