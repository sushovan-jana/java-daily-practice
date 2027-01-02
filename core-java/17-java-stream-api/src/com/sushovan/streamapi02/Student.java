package com.sushovan.streamapi02;

import java.util.List;

public class Student {
	private String studentName;
	private List<String> phoneNumber;
	private List<String> nickName;

	public Student(String studentName, List<String> phoneNumber, List<String> nickName) {
		super();
		this.studentName = studentName;
		this.phoneNumber = phoneNumber;
		this.nickName = nickName;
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

	public List<String> getNickName() {
		return nickName;
	}

	public void setNickName(List<String> nickName) {
		this.nickName = nickName;
	}

	@Override
	public String toString() {
		return "Student [studentName=" + studentName + ", phoneNumber=" + phoneNumber + ", nickName=" + nickName + "]";
	}

}
