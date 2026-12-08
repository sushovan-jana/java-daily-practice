package com.sushovan.collection.arraylist;

import java.util.ArrayList;

public class Driver10 {
	public static void main(String[] args) {
		ArrayList<String> list = new ArrayList<>();
		list.add("Java");
		list.add("Python");
		list.add("Spring Core");
		list.add("Spring AI");
		
//		System.out.println(list.get(list.size())); // IndexOutOfBoundException
		System.out.println(list.get(list.size() - 1)); // Spring AI

		String remove = list.remove(list.size());
		System.out.println(remove); // Exception will occur

	}
}
