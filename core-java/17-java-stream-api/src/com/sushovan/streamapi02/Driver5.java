package com.sushovan.streamapi02;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/*
 * Task:
 * Extract all student nicknames and store the length of each nickname in a single list.
 */

public class Driver5 {
	public static void main(String[] args) {
		Student student1 = new Student("Aarav Sharma", List.of("9876543210", "9123456789"), List.of("Avi", "Aru"));
		Student student2 = new Student("Priya Patel", List.of("9988776655"), List.of("Pihu"));
		Student student3 = new Student("Rohan Verma", List.of("9445566778", "9332211001", "9001122334"), List.of("Ro", "Rocky"));
		Student student4 = new Student("Sneha Reddy", List.of("9811223344", "9822334455"), List.of("Sneh", "Choti", "Reddy"));
		Student student5 = new Student("Vikram Singh", List.of("9765432109"), List.of("Vicky"));
		Student student6 = new Student("Ananya Nair", List.of("9654321098", "9543210987"), List.of("Anu", "Nanu"));
		Student student7 = new Student("Karthik Iyer", List.of("9432109876", "9321098765"), List.of("Kart", "Kittu"));
		Student student8 = new Student("Meera Joshi", List.of("9109876543"), List.of("Mee"));
		Student student9 = new Student("Aditya Kulkarni", List.of("9845012345", "9845067890"), List.of("Adi", "Adu"));
		Student student10 = new Student("Divya Menon", List.of("9900112233", "9900445566"), List.of("Divi", "Dee"));

		List<Student> listOfStudents = new ArrayList<>();
		listOfStudents.add(student1);
		listOfStudents.add(student2);
		listOfStudents.add(student3);
		listOfStudents.add(student4);
		listOfStudents.add(student5);
		listOfStudents.add(student6);
		listOfStudents.add(student7);
		listOfStudents.add(student8);
		listOfStudents.add(student9);
		listOfStudents.add(student10);
		
		/*
		 * Process:
		 * 1. Extract the list of nicknames from each Student.
		 * 2. Iterate through each nickname in those lists.
		 * 3. Calculate the length of each nickname and return as a Stream.
		 * 4. Collect all lengths into a single flattened List.
		 */

		Stream<Integer> streamOfLengthCount = listOfStudents.stream().flatMap(student -> {
			List<String> eachStuNickNameList = student.getNickName();
			List<Integer> listOfNickNameLengthCount = new ArrayList<>();
			for (String str : eachStuNickNameList) {
				Integer lengthOfStr = str.length();
				listOfNickNameLengthCount.add(lengthOfStr);
			}
			
			return listOfNickNameLengthCount.stream();
		});
		
		List<Integer> flattenedList = streamOfLengthCount.collect(Collectors.toList());
		System.out.println(" Result : " + flattenedList);

		
	}
}
