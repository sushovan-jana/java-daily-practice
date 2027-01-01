package com.sushovan.streamapi01;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/*
 * Find the duplicates in the list of String !
 */
public class Driver1 {
	public static void main(String[] args) {
		List<String> listOfString = Arrays.asList("A", "B", "A", "D", "E", "A", "F", "C", "D", "E");
		/*
		 * 1. Maintain one Set to see the element has been traversed or not.
		 * 2. Maintain another Set to store the unique ones.
		 */
		Set<String> seenSet = new HashSet<>();
		Set<String> duplicateFound = new HashSet<>();
		
		for (String str : listOfString) {
			boolean isAdded = seenSet.add(str);
			/*
			 * If isAdded is false then add that in the uniqueStrings Set
			 * Example : 
			 * 	In case of "A", first time in the 0 index appeared.
			 * 	Then, at the 2nd index. At this time in seenSet already "A" is added then again for the 2nd index
			 * 	add() method will return false.
			 * 	Here the condition is, if add() returns false then add to uniqueStrings set.
			 * 	For, 2nd and 5th index isAdded will be false.
			 * 	So, in uniqueStrings 2nd indexed "A" will be added and as it is set the 5th indexed "A" will not be
			 * 	added.
			 * 	As a result we are getting duplicate one present in the list.
			 */
			if (!isAdded) {
				duplicateFound.add(str);
			}
		}
		
		System.out.println(" Original list's elements are : " + listOfString);
		
		System.out.println(" Duplicates elements are : " + duplicateFound);

	}
}
