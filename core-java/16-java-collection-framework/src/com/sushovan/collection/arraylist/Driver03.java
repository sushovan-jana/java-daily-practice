package com.sushovan.collection.arraylist;

import java.util.ArrayList;

/**
 * Understanding about set() vs add() method in ArrayList...
 */
public class Driver03 {
	public static void main(String[] args) {
		ArrayList<String> list = new ArrayList<>();
		list.add("A");
		list.add("T");
		list.add("M");
		
		list.set(1, "S1"); // will change the value in the existing index
		list.add(1, "A1"); // will add one element in the specified index and the previous element will be moved towards right
		
		System.out.println(list);

		System.out.println(list.size()); // 4

	}
}
