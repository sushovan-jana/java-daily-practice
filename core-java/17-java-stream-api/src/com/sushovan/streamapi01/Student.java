package com.sushovan.streamapi01;

import java.util.ArrayList;
import java.util.List;

public class Student {
	private String studentName;
	private List<String> phoneNumber = new ArrayList<>();

	public Student(String studentName, List<String> phoneNumber) {
		super();
		this.studentName = studentName;
		this.phoneNumber = phoneNumber;
	}

	public String getStudentName() {
		return studentName;
	}

	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}

	public List<String> getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(List<String> phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	@Override
	public String toString() {
		return "Student [studentName=" + studentName + ", phoneNumber=" + phoneNumber + "]";
	}
	
}
