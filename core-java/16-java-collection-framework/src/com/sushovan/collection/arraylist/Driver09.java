package com.sushovan.collection.arraylist;

import java.util.ArrayList;
import java.util.Arrays;

public class Driver09 {
	public static void main(String[] args) {
		ArrayList<String> list = new ArrayList<>(Arrays.asList("A", "B", "C", "D", "E", "F"));
		System.out.println(list);

		boolean isAdded = list.addAll(list);
		System.out.println(isAdded);

		System.out.println(list);

	}
}
