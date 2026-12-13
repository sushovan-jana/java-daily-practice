package com.kodewala.collection8;

/*
 * Contract b/w equals() & hashCode() method 
 * 
 * If we don't maintain right contract b/w hashCode() and equals() together
 * then hashing based collection may not work properly as expected...
 */
public class Driver1 {
	public static void main(String[] args) {
		/*
		 * If objects are meaningfully same then their hashCode is also same
		 * 			OR
		 * If objects are different their hashCode is also different
		 */
		String s1 = "Sushovan";
		String s2 = "Sushovan Jana";
		
		System.out.println(s1.equals(s2));
		System.out.println(s1.hashCode() + " || " + s2.hashCode());
		
		/*
		 * If two objects have same hashCode, those objects may or may not be equal.
		 * May equal -> both objects are same
		 * May not -> hash collison -> JVM returns same hashCode for tow different objects
		 */
		


	}
}
