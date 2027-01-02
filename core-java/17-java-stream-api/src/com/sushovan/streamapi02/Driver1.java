package com.sushovan.streamapi02;

import java.util.List;
import java.util.stream.Collectors;

/*
 * Task :
 * 	input : [1, 2, 3, 4]
 * 	output : ["value is 1", "value is 2", "value is 3", "value is 4"]
 */
public class Driver1 {
	public static void main(String[] args) {
		List<Integer> listOfIntegers = List.of(1, 2, 3, 4); 
		List<String> resultList = listOfIntegers.stream().map(i -> "value is " + i).collect(Collectors.toList());
		System.out.println(resultList);

	}
}
