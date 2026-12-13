package com.kodewala.collection8;

import java.util.HashSet;
import java.util.Set;

public class Driver {
	public static void main(String[] args) {
		/*
		 * default capacity : 16
		 * LoadFactor : default 0.75 ---> 75%
		 * ThreasHold : 12
		 * Once you add 13th element (more than 75%) the capacity will be doubled (16 to 32)
		 */
		Set<String> set = new HashSet<>();
		set.add("BLR1"); // 1st element
		set.add("BLR2");
		set.add("BLR3");
		set.add("BLR4");
		set.add("BLR5");
		set.add("BLR6");
		set.add("BLR7");
		set.add("BLR8");
		set.add("BLR9");
		set.add("BLR10");
		set.add("BLR11");
		set.add("BLR12"); // 12th element
		
		System.out.println(set);
		/*
		 * When 32nd line will be executed the capacity will be doubled i.e 16 to 32
		 * Threashold will be 24
		 * While resizing happens at that time rehashing will be happened.
		 * For rehashing again the index will be calculated for all the previously added element
		 * and they will be moved to new indexes calculated by formula hashCode % (Capacity - 1)
		 * The previously added elements will get new indexes because of capacity changes...
		 */
		set.add("BLR13");

	}
}
