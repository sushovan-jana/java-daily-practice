package com.kodewala.collection11;

//import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class Driver {
	public static void main(String[] args) {
		Set<String> set = new LinkedHashSet<>();
		
		set.add("BLR");
		set.add("DELHI");
		set.add("GGN");
		set.add("CH");
		set.add("HYD");
		System.out.println(set);

	}
}
