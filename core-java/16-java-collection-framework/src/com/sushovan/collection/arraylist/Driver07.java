package com.sushovan.collection.arraylist;

import java.util.ArrayList;

public class Driver07 {
	public static void main(String[] args) {
		ArrayList<Integer> list = new ArrayList<>();
		list.add(1000);
		list.add(200);
		list.add(100);
		list.add(5000);
		
		list.clear(); // this method will removle all the elements from ArrayList and will make the list empty
		System.out.println(list.size()); // 0
		System.out.println(list.isEmpty()); // true
		System.out.println(list); // []

	}
}
