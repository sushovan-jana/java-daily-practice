package com.sushovan.collection.arraylist;

import java.util.ArrayList;

public class Driver13 {
	public static void main(String[] args) {
		ArrayList<Integer> list = new ArrayList<>(5);
		list.add(10);
		list.add(30);
		
		list.ensureCapacity(20);
		list.add(30);
		System.out.println(list.size());

	}
}
