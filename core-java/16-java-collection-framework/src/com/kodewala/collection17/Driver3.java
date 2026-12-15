package com.kodewala.collection17;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class Driver3 {
	public static void main(String[] args) {
		Map<String, String> map = new HashMap<>();
		map.put("P101", "Laptop");
		map.put("P102", "Smartphone");
		map.put("P103", "Wireless Mouse");
		map.put("P104", "Mechanical Keyboard");
		map.put("P105", "USB-C Hub");
		
//		convert the map to set of entries (Map ---> Set ---> apply Iterator)
		/*
		 * 1. map.entrySet() will return a Set of EntrySet.
		 * 2. On that Set (that contains a group of entrySet) we can call iterator.
		 * 3. hasNext() will check the present of next element.
		 * 4. next() will help to get each entry from the Set of EntrySet.
		 * 5. after getting each entry we can get key & value.
		 * 6. getKey() will give the key from corresponding entry.
		 * 7. getValue() will give the value from corresponding entry.
		 */
		Set<Entry<String,String>> set = map.entrySet();
		Iterator<Entry<String, String>> iterator = set.iterator();
		
		while (iterator.hasNext()) {
			Entry<String, String> entry = iterator.next();
			System.out.println(entry.getKey() + " -> " + entry.getValue());
		}
	}
}
