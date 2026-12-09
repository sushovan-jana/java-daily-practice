package com.sushovan.collection.arraylist;

import java.util.ArrayList;

public class Driver14 {
	public static void main(String[] args) {
		ArrayList<Integer> list = new ArrayList<>(100);
		list.add(10);
		list.add(20);
		list.add(99);
		list.trimToSize(); // unnecessary spaces will be moved / removed --> freeUp space
		
		System.out.println(list.size());

	}
}
