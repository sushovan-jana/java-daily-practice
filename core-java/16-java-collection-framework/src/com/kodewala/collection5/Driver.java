package com.kodewala.collection5;

import java.util.LinkedList;

/**
 * Random read / Access an element -> 0(N)
 * 	We don't know the direct address of an element and need to check all the elements (till we get desired element)...
 */
public class Driver {
	public static void main(String[] args) {
//		creating linkedlist which can store an element...
		LinkedList<String> list = new LinkedList<>();
		list.add("BLR");
		list.add("CH");
		list.add("HYD");
		list.add("MYSORE");
		list.add("DL");
		list.add("CG");
		list.add("AHM");
		
		list.add(2, "Something");
		
		int size = list.size();
		System.out.println(size);

		String string = list.get(4);
		System.out.println(string);

		
		System.out.println(list);

	}
}
