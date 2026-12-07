package com.sushovan.collection.arraylist;

import java.util.ArrayList;

public class Driver01 {
	public static void main(String[] args) {
		ArrayList<Integer> list = new ArrayList<>(); // for now capacity is 0
		System.out.println(list.size()); // 0

		list.add(12); // In this line capacity becomes 10
		System.out.println(list.size()); // 1

		list.add(54);
		list.add(32);
		list.add(10);
		list.add(65);
		/**
		 * When arrayList reaches its max capacity then a new arraylist
		 * object will be created with new capacity
		 * newcapacity = {(currentCapacity x 3/2) + 1}
		 */
		System.out.println(list);
		
		/**
		 * We can create arrayList object with a specified capacity:
		 */
		ArrayList<String> arrayList = new ArrayList<>(30);
		System.out.println(arrayList.size());

		arrayList.add("Abc");
		arrayList.add("Cde");
		arrayList.add("Efg");
		arrayList.add("Ghi");
		arrayList.add(null);
		arrayList.add(null);
		System.out.println(arrayList.size());
		
		System.out.println(arrayList.get(6)); // RuntimeException : IndexOutOfBoundException

		arrayList.trimToSize(); 
		System.out.println(arrayList.size());

		System.out.println(arrayList);

	}
}
