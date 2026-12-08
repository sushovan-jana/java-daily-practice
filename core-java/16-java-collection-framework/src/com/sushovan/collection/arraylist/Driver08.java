package com.sushovan.collection.arraylist;

import java.util.ArrayList;
import java.util.Arrays;

public class Driver08 {
	public static void main(String[] args) {
		ArrayList<Integer> list = new ArrayList<>(Arrays.asList(1, 2, 10, 20, 30));
		
		/**
		 * We'll get RunTimeException : ConcurrentModificationException
		 */
		for (Integer integer : list) {
			if (integer == 10) {
				list.remove(integer);
			}
		}
		
		System.out.println(list);

	}
}
