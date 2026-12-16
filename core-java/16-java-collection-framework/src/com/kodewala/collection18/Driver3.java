package com.kodewala.collection18;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Driver3 {
	public static void main(String[] args) {
		List<String> list = new ArrayList<>();
		list.add("A");
		list.add("B");
		list.add("C");
		list.add("D");
		list.add("E");
		
		List<String> unmodifiableList = Collections.unmodifiableList(list);
//		unmodifiableList.add("F");
//		unmodifiableList.set(1, "BB");
		list.add("F");
		list.add("G");
		
		System.out.println(unmodifiableList);
		
		System.out.println(list);

	}
}
