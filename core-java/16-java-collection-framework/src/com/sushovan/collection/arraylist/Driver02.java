package com.sushovan.collection.arraylist;

import java.util.ArrayList;

public class Driver02 {
	public static void main(String[] args) {
		ArrayList<Integer> list = new ArrayList<>();
		list.add(10);
		list.add(54);
		list.add(31);
		list.add(13);
		
		System.out.println(list.size()); // 4
		System.out.println(list.get(3)); // 13
		System.out.println(list.get(4)); // IndexOutOfBoundException

	}
}
