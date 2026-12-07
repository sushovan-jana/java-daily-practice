package com.sushovan.collection.arraylist;

import java.util.ArrayList;

public class Driver04 {
	public static void main(String[] args) {
		ArrayList<String> list = new ArrayList<>();
		list.add("Python");
		list.add(null);
		list.add("JS");
		list.add(null);
		list.add("Java");
		list.add(null);
		System.out.println(list.size()); // 6
		list.remove(null); // It will remove one null that appears first, in this case at 1st index...
		System.out.println(list.size()); // 5

	}
}
