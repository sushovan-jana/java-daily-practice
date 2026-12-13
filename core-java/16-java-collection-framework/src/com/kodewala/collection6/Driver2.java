package com.kodewala.collection6;

public class Driver2 {
	@SuppressWarnings("unused")
	public static void main(String[] args) {
		String city = "BLR";
		int hashCode = city.hashCode(); // Apply some formula --> get the index
//		System.out.println(hashCode); // 65864
		
		String city1 = "Chennai";
		String city2 = "Chennai";
		
		int hash1 = city1.hashCode();
		int hash2 = city2.hashCode();
		
		System.out.println(hash1 + " == " + hash2);

	}
}
