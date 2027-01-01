package com.sushovan.streamapi01;

import java.util.ArrayList;
import java.util.List;

/*
 * Getting started with map() and flatMap() !
 */
public class Driver4 {
	public static void main(String[] args) {
		List<Integer> listOfIntegers1 = List.of(1, 2, 3, 4);
		List<Integer> listOfIntegers2 = List.of(5, 6, 7);
		List<Integer> listOfIntegers3 = List.of(8, 9, 10, 11, 12);
		
		/*
		 * Here I am storing List<Integer> type of data
		 * list -> Outer list
		 * listOfIntegers1 -> Inner list
		 * 
		 * The list which is containing a list is nested list.
		 */
		List<List<Integer>> list = new ArrayList<>();
		list.add(listOfIntegers1);
		list.add(listOfIntegers2);
		list.add(listOfIntegers3);
		
		/*
		 * List<Integer> innerList1 = list.get(0); System.out.println(innerList1);
		 * System.out.println(innerList1.get(0));
		 */
		
		
		System.out.println(" Before : " + list);
		
		/*
		 * Task : Take out every element from inner lists and store in one list
		 */
		
		List<Integer> flatList = flatList(list);
		System.out.println(" After : " + flatList);

	}

	public static List<Integer> flatList(List<List<Integer>> list) {
		ArrayList<Integer> resultList = new ArrayList<Integer>();
		for (List<Integer> l1 : list) {
			for (Integer i : l1) {
				resultList.add(i);
			}
		}
		
		return resultList;
	}
}
