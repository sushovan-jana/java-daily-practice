package com.kodewala.streamapi04;

import java.util.stream.IntStream;

/*
 * Find second non-repeating character.
 */
public class Driver2 {
	public static void main(String[] args) {
		String string = "swiss";
		IntStream limit = string.chars().filter(c -> string.indexOf(c) == string.lastIndexOf(c))
		.skip(1).limit(1);
		limit.forEach(c -> System.out.println((char)c));
	}
}
