package com.sushovan.streamapi01;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;

/*
 * Find the duplicate Strings in a list !
 * Using stream api concept
 */
public class Driver2 {
	public static void main(String[] args) {
		List<String> listOfStrings = Arrays.asList("A", "B", "C", "D", "B", "A", "D", "F", "G", "A", "I", "Z", "L");
		Map<String, Long> collectedStrings = listOfStrings.stream()
			.collect(Collectors.groupingBy(str -> str, Collectors.counting()));
		List<Entry<String, Long>> resultList = collectedStrings.entrySet().stream().filter(e -> e.getValue() > 1).collect(Collectors.toList());
//		System.out.println(resultList);
		resultList.stream().forEach(c -> System.out.println(c.getKey()));

	}
}
