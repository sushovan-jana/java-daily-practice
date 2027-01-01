package com.sushovan.streamapi01;

import java.util.ArrayList;
import java.util.List;

public class Driver5 {
	public static void main(String[] args) {
		List<String> listOfStrings1 = List.of(" Hello I am", " Sushovan ", "Jana", " living in ", " Bangalore");
		List<String> listOfStrings2 = List.of(" How ", " are ", "you");
		List<String> listOfStrings3 = List.of(" Happy ", "New", " Year");
		
		List<List<String>> listOfString = new ArrayList<>();
		listOfString.add(listOfStrings1);
		listOfString.add(listOfStrings2);
		listOfString.add(listOfStrings3);
		
		System.out.println(" Before : " + listOfString);
		
		/*
		 * Turn those strings into single list
		 */
		List<String> mergedList = mergedList(listOfString);
		System.out.println(" After : " + mergedList);


	}

	public static List<String> mergedList(List<List<String>> listOfString) {
		ArrayList<String> mergedList = new ArrayList<String>();
		for (List<String> l : listOfString) {
			for (String s : l) {
				mergedList.add(s);
			}
		}
		
		return mergedList;
	}
}
