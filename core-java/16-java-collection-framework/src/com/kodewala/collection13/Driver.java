package com.kodewala.collection13;

import java.util.Set;
import java.util.TreeSet;

public class Driver {
	public static void main(String[] args) {
		
		Set<String> set = new TreeSet<>();
		set.add("Bangalore");
		set.add("Mumbai");
		set.add("Mysore");
		set.add("Delhi");
		set.add("Ddn");
		set.add("Mysore"); // this will be skipped
		
		System.out.println(set);
		System.out.println("Mumbai".compareTo("Bangalore")); // if +ve then first one is greater
		System.out.println("B".compareTo("D")); // -ve number means first one is smaller
		System.out.println("HI".compareToIgnoreCase("hi")); // 0

	}
}
