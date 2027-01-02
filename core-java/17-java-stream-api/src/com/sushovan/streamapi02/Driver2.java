package com.sushovan.streamapi02;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/*
 * Task :
 * input : ["hello world", "sushovan jana", "selenium express"]
 * output : ["hello", "world", "sushovan", "jana", "selenium", "express"]
 */
public class Driver2 {
	public static void main(String[] args) {
		List<String> listOfStrings = List.of("hello world", "sushovan jana", "happy new year", "2027");
		List<List<String>> resultList1 = listOfStrings.stream().map(str -> {
			String[] strArray = str.split(" ");
			return Arrays.asList(strArray);
		}).collect(Collectors.toList());
		
		System.out.println(resultList1);
		
		List<String> resultList2 = new ArrayList<>();
		for (List<String> l : resultList1) {
			for (String s : l) {
				resultList2.add(s);
			}
		}
		
		System.out.println(resultList2);
	}
}
