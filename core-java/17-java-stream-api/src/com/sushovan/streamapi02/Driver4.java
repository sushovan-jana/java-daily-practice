package com.sushovan.streamapi02;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import com.sushovan.streamapi01.Student;

/*
 * Task : 
 * From each student object take out the List of numbers
 * and store each number in one list
 */
public class Driver4 {
	public static void main(String[] args) {
		Student student1 = new Student("Aarav Sharma", List.of("9876543210", "9123456789"));
		Student student2 = new Student("Priya Patel", List.of("9988776655"));
		Student student3 = new Student("Rohan Verma", List.of("9445566778", "9332211001", "9001122334"));
		Student student4 = new Student("Sneha Reddy", List.of("9811223344", "9822334455"));
		Student student5 = new Student("Vikram Singh", List.of("9765432109"));
		Student student6 = new Student("Ananya Nair", List.of("9654321098", "9543210987"));
		Student student7 = new Student("Karthik Iyer", List.of("9432109876", "9321098765", "9210987654"));
		Student student8 = new Student("Meera Joshi", List.of("9109876543"));
		Student student9 = new Student("Aditya Kulkarni", List.of("9845012345", "9845067890"));
		Student student10 = new Student("Divya Menon", List.of("9900112233", "9900445566"));

		List<Student> listOfStudents = new ArrayList<Student>();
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
		 * How I will do :
		 * 1. Will put the listOfStudents in one stream.
		 * 2. We will use flatMap().
		 * 3. Using flatMap() we'll take out the List<String> i.e phone numbers.
		 * 4. Each phone number list will be converted into Stream.
		 * 5. From Stream the elements will be collected in one List.
		 */
		
		List<String> flattenedList = listOfStudents.stream().flatMap(student -> {
			List<String> listOfEachStudPhoneNum = student.getPhoneNumber();
			return listOfEachStudPhoneNum.stream();
		}).collect(Collectors.toList());
		
		System.out.println(flattenedList);

	}
}
