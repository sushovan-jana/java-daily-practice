package com.kodewala.collection17;

import java.util.Iterator;
import java.util.List;

public class Driver4 {
	public static void main(String[] args) {
		List<Integer> listOfIntegers = List.of(1, 2, 3, 4, 5, 12, 23, 34);
		Iterator<Integer> iterator = listOfIntegers.iterator();
//		legacy approach
		while (iterator.hasNext()) {
			System.out.println(" " + iterator.next());
		}
		
//		java 1.8 appraoch using forEachRemaining
		iterator.forEachRemaining(i -> System.out.println(" " + i));
	}
}
