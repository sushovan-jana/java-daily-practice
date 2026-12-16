package com.kodewala.collection18;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Driver2 {
	public static void main(String[] args) {
		List<String> list = new ArrayList<>();
		list.add("Delhi");
		list.add("Bangalore");
		list.add("Gurugram");
		list.add("Ahmedabad"); // modCount = 4, expectedModCount = 4
		
		Iterator<String> itr = list.iterator();
		while (itr.hasNext()) {
			String element = itr.next();
			
//			remove the element at index 2
			list.remove(2);
			System.out.println(list);

			System.out.println(element);

		}
	}
}
