package com.kodewala.streamapi02;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

/*
 * Task : Find the nth highest salary
 * 	1. Remove dupliates
 * 	2. Sort -> high to low
 *  3. skip N
 */
public class Driver3 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		List<Integer> ctcList = Arrays.asList(600000, 850000, 1200000, 600000, 1500000, 850000, 1800000, 950000,
				1200000, 600000, 250000, 550000, 270000, 780000, 450000);
		
		System.out.println("Enter number : ");
		int number = scanner.nextInt();
		System.out.println(number + " no. highest salary is  : ");

		/*
		 * 1. Opening stream pipeline
		 * 2. Removing the duplicates using distinct()
		 * 3. Sorting from high to low using sorted() 
		 */
		ctcList.stream().distinct().sorted((input1, input2) -> input2 - input1)
		/*
		 * 4. Skipping the first salary that is the highest using skip()
		 */
		.skip(number - 1).limit(1)
		.forEach(salary -> System.out.println(salary));
		
		scanner.close();
	}
}
