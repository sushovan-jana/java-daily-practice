package com.sushovan.streamapi01;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

/*
 * Task :
 * input -> Arav ---> output -> List<Integer> (phoneNumbers)
 */
public class Driver8 {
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
		
		System.out.println(listOfStudents);
		
		/*
		 * 1. This function will take the Student object.
		 * 2. It will extract the List<String> i.e phone numbers.
		 * 3. Will return the phone number list.
		 */
		Function<Student, List<String>> funStudentToListOfString = (s -> s.getPhoneNumber());
		
		List<String> resultList = flatMap(listOfStudents, funStudentToListOfString);
		System.out.println(resultList);

	}
	
	public static List<String> flatMap(List<Student> listOfStudents, Function<Student, List<String>> funStudentToListOfString) {
		List<String> resultList = new ArrayList<>();
		/*
		 * How I will process ?
		 * 1. Take out each Student object.
		 * 2. From each object take out the list of Strings.
		 * 3. From each list of Strings take out the Strings.
		 * 4. Add those Strings in one List.
		 * 5. return the final resultList.
		 */
		
		/*
		 * 1. Taking out each student from List<Student>.
		 */
		for (Student student : listOfStudents) {
			/*
			 * From each Student object taking out List<String> i.e list of phone numbers.
			 */
			List<String> listOfPhoneNumbers = student.getPhoneNumber();
			/*
			 * From each List<String> i.e phone numbers taking out each phone number.
			 */
			for (String eachPhNum : listOfPhoneNumbers) {
				/*
				 * Adding each string (phone number) in result list.
				 */
				resultList.add(eachPhNum);
			}
		}
		
		return resultList;

	}
}
