package com.kodewala.collection17;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class Driver2 {
	public static void main(String[] args) {
		Set<String> products = new HashSet<>();
		products.add("Laptop");
		products.add("Smartphone");
		products.add("Wireless Mouse");
		products.add("Mechanical Keyboard");
		products.add("USB");
		products.add("Headphones");
		
//		Iterator
		Iterator<String> iterator = products.iterator();
		while (iterator.hasNext()) {
			System.out.println(iterator.next());
		}

	}
}
