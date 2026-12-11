package com.kodewala.collection15;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Driver {
	public static void main(String[] args) {
		Set<String> set = new HashSet<>();
		set.add("XYZ"); // hashMap --> key = XYZ, value ? = dummy value
		System.out.println();

//		storing key and value...
		Map<String, String> map = new HashMap<>(); // Default capcity : 16
		map.put("KA", "BLR");
		map.put("TN", "CH");
		map.put("TS", "HYD");
		map.put("AP", "VPT");
		String put = map.put("KA", "DUMMY"); // If key already there then it will check the value different or not if different then override the value
		System.out.println(put); // map.put("KA", "DUMMY") --> duplicate key found and returns the old value

		map.put("MP", "BP");
		
		System.out.println(map);
		
	}
}
