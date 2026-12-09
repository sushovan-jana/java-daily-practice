package com.sushovan.collection.arraylist;

import java.util.ArrayList;
import java.util.Arrays;

public class Driver16 {
	public static void main(String[] args) {
		ArrayList<Integer> list = new ArrayList<>(
				Arrays.asList(101, 12, 20, 225, 30, 31, 403)
				);
		
		System.out.println(list.size());

		
		list.removeIf(integer -> integer % 2 == 0);
		
		System.out.println(list.size());

		
		System.out.println(list);

		
	}
}
