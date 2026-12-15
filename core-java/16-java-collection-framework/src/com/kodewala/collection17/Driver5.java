package com.kodewala.collection17;

import java.util.List;
import java.util.Spliterator;

public class Driver5 {
	public static void main(String[] args) {
		List<Integer> listOfIntegers = List.of(20, 22, 31, 30, 84, 92, 20, 12, 23, 42, 38);
		Spliterator<Integer> spliterator1 = listOfIntegers.spliterator();
		Spliterator<Integer> spliterator2 = spliterator1.trySplit();
//		System.out.println(spliterator1.estimateSize());
//		System.out.println(spliterator2.estimateSize());
		
		System.out.println(" splitIterator 1 values -->");
		spliterator1.forEachRemaining(e -> System.out.println(" ->" + e)); // from index 5 to 10
		System.out.println(" splitIterator 2 values -->");
		spliterator2.forEachRemaining(e -> System.out.println(" ->" + e)); // from index 0 to 4
		
	}
}
