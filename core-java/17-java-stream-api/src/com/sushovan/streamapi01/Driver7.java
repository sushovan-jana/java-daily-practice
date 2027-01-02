package com.sushovan.streamapi01;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

public class Driver7 {
	public static void main(String[] args) {
		Function<String, List<String>> funStringToStringArray = new Function<>() {
			
			@Override
			public List<String> apply(String str) {
				String[] strArray = str.split("");
				return Arrays.asList(strArray);
			}
		};
		
		List<String> resultList = funStringToStringArray.apply("Sushovan");
		System.out.println(resultList);
		
		List<String> listOfStrings = List.of("Happy", "New", "Year");
		System.out.println(" Before : " + listOfStrings);
		List<String> finalOutput = flatMap(listOfStrings, funStringToStringArray);
		System.out.println(" After : " + finalOutput);

	}
	
	public static List<String> flatMap(List<String> listOfStrings, Function<String, List<String>> mapperFunction) {
		ArrayList<String> resultList = new ArrayList<>();
		for (String str : listOfStrings) {
			List<String> listOfString = mapperFunction.apply(str);
			for (String str2 : listOfString) {
				resultList.add(str2);
			}
		}
		
		return resultList;
	}
}
