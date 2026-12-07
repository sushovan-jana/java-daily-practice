package com.kodewala.collection11;

import java.util.Set;
import java.util.TreeSet;

public class Driver1 {
	public static void main(String[] args) {
		Set<String> set = new TreeSet<>(); // Time Complexity : 0(log N)
		set.add("bangalore"); 
		set.add("chennai");
		set.add("bang"); // Internally uses : Comparable interface's compareTo()
//		zero --> same/duplicate
//		-ve --> first one is smaller
//		+ver --> first one is larger
		System.out.println(set);

	}
}
