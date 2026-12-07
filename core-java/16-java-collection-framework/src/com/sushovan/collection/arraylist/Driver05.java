package com.sushovan.collection.arraylist;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Driver05 {
	public static void main(String[] args) {
		List<Integer> asList = Arrays.asList(10, 1, 20, 21, 4, 32);
		ArrayList<Integer> list = new ArrayList<>(asList);
		Integer remove = list.remove(2); // remove and return the Integer object specified in the index 2
		System.out.println(remove); // will return what has been returned
		boolean res = list.remove(Integer.valueOf(32)); // overloaded remove method takes Integer object as input...
		System.out.println(res);

	}
}
