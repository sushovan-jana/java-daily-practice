package com.sushovan.streamapi02;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Driver3 {
	public static void main(String[] args) {
		List<String> listOfStrings = List.of("Happy new year", "2027", "sushovan jana", "hello world");
		List<String> resultList = listOfStrings.stream().flatMap(str -> {
			String[] strArray = str.split(" ");
			return Arrays.stream(strArray);
		}).collect(Collectors.toList());
		
		System.out.println(resultList);

	}
}
