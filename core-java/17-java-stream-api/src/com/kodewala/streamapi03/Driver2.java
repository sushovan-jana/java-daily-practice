package com.kodewala.streamapi03;

public class Driver2 {
	public static void main(String[] args) {
		String name = "swiss";
//		System.out.println(name.indexOf('s') + " and last index " + name.lastIndexOf('s'));
//		System.out.println(name.indexOf('w') + " and last index " + name.lastIndexOf('w'));
//		System.out.println(name.indexOf('i') + " and last index " + name.lastIndexOf('i'));
		
//		converting name string to char array
		char[] charArray = name.toCharArray();
		
		for (int i = 0; i < charArray.length; i++) {
			if (name.indexOf(charArray[i]) == name.lastIndexOf(charArray[i])) {
				System.out.println(" using traditional for loop concept : ");

				System.out.println(" -> " + charArray[i]);
				break;

			}
		}
		
		System.out.println(" ");

		System.out.println(" using stream api concept : ");

		Character result = name.chars().mapToObj(c -> (char) c)
								.filter(c -> name.indexOf(c) == name.lastIndexOf(c))
								.findFirst()
								.get();
		
		System.out.println(" -> " + result);

	}
}
