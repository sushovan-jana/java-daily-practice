package com.sushovan.collection.arraylist;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Driver06 {
	public static void main(String[] args) {
		List<String> asList = Arrays.asList("A", "B", "C", "D", "E", "F", "G", "H", "I", "J");
		ArrayList<String> list = new ArrayList<>(asList);
		List<String> subList = list.subList(1, 5); // from start index to (end - 1) index elements will praticipate
		System.out.println(subList);

		String set = subList.set(0, "X"); // in list this changes will also be reflected...
		/**
		 * set() returns the older value and put the new value / element
		 */
		System.out.println(" RETURNED VALUE :  " + set);

		System.out.println(list);
		System.out.println(subList);

	}
}
