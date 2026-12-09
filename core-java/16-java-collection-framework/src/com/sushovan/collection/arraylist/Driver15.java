package com.sushovan.collection.arraylist;

import java.util.ArrayList;

public class Driver15 {
	public static void main(String[] args) {
		ArrayList<String> list = new ArrayList<>();
		list.add("Java");
		list.add("CSS");
		list.add("Spring");
		list.add(null);
		list.add("CSS");
		list.add(null);
		list.add("CSS");
		list.add("Python");
		list.add("Java");
		list.add("CSS");
		list.add(null);
		
		System.out.println(list.contains(null)); // true
		System.out.println(list.indexOf(null)); // first index : 3
		System.out.println(list.lastIndexOf("Something")); // if value not present then we'll get -ve number
		System.out.println(list.lastIndexOf("CSS"));
		System.out.println(list.lastIndexOf(null)); // in which index null occurs last time...

	}
}
