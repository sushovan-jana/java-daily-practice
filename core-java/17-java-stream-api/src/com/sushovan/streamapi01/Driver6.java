package com.sushovan.streamapi01;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class Driver6 {
	public static void main(String[] args) {
		Function<String, Integer> funStringToInteger = new Function<>() {
			
			@Override
			public Integer apply(String str) {
				int length = str.length();
				return length;
			}
		};
		
		Integer lengthOfName = funStringToInteger.apply("Sushovan");
		System.out.println(lengthOfName);
		
		/*
		 * Task : We'll give a listOfString and in result want
		 * theirs length in a list
		 */
		
		List<String> listOfStrings = List.of("Happy", "New", "Year");
		List<Integer> listOfLengthCount = map(listOfStrings, funStringToInteger);
		System.out.println(listOfLengthCount);
	}
	
	public static List<Integer> map(List<String> listOfStrings, Function<String, Integer> mapperFunction) {
		ArrayList<Integer> resultList = new ArrayList<Integer>();
		for (String str : listOfStrings) {
			Integer length = mapperFunction.apply(str); // mapping : String -> Integer // bob -> 3
			resultList.add(length);
		}
		
		return resultList;
	}
	
	
}
