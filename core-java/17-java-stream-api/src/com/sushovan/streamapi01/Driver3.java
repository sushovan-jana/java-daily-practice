package com.sushovan.streamapi01;

import java.util.Arrays;
import java.util.List;

public class Driver3 {
	public static void main(String[] args) {
		List<String> listOfStrings = Arrays.asList("A", "B", "C", "DEF", "GH", "IJKL", "WXYZ");
		String[] array = listOfStrings.stream().toArray(s -> new String[s]);
		System.out.println(Arrays.toString(array));

	}
}
