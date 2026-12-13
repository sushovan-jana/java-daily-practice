package com.kodewala.collection6;

import java.util.HashSet;

public class Driver4 {
	public static void main(String[] args) {
//		default capacity : 16 (index 0 to 15)
		HashSet<String> hashSet = new HashSet<>();
		hashSet.add("A");
		hashSet.add("B");
		hashSet.add("C");
		hashSet.add("A");
		hashSet.add("Z");
		hashSet.add("C");
		hashSet.add("BLR"); // Will be placed in 9th index : formula ==> ("BLR".hashCode() ^ ("BLR".hashCode >>> 16)) & 15
		System.out.println(hashSet);
		
		/**
		 * They are using bitwise AND operator to get the index from hashCode they calculated
		 *  Formula : hash & (N - 1) // N is the capcity of the bucket...
		 *  (hash & 15) --> This will givei index between 0 to 15
		 */
		
		String eleString = "BLR";
		
		int hashCode = eleString.hashCode();
		
//		FORMULA -> How add() method works internally ?
		
		int spreadHash = hashCode^(hashCode >>> 16);
		
		System.out.println(hashCode);
		
		int index = spreadHash & 15;
		System.out.println(index);
		
		boolean doContains = hashSet.contains("a");
		System.out.println(doContains);
		
		boolean remove = hashSet.remove("C");
		System.out.println(remove);

	}
} 
