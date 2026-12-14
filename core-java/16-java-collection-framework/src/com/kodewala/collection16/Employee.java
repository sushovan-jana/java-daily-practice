package com.kodewala.collection16;

import java.util.Objects;

public class Employee implements Comparable<Employee> {
	private String empId;
	private String empName;
	private String empDepartment;
	private String empPhoneNumber;

	public Employee(String empId, String empName, String empDepartment, String empPhoneNumber) {
		super();
		this.empId = empId;
		this.empName = empName;
		this.empDepartment = empDepartment;
		this.empPhoneNumber = empPhoneNumber;
	}

	public String getEmpId() {
		return empId;
	}

	public void setEmpId(String empId) {
		this.empId = empId;
	}

	public String getEmpName() {
		return empName;
	}

	public void setEmpName(String empName) {
		this.empName = empName;
	}

	public String getEmpDepartment() {
		return empDepartment;
	}

	public void setEmpDepartment(String empDepartment) {
		this.empDepartment = empDepartment;
	}

	public String getEmpPhoneNumber() {
		return empPhoneNumber;
	}

	public void setEmpPhoneNumber(String empPhoneNumber) {
		this.empPhoneNumber = empPhoneNumber;
	}

	@Override
	public int hashCode() {
		return Objects.hash(empDepartment, empId, empPhoneNumber);
	}

	@Override
	public int compareTo(Employee anotherEmployee) {
		String anotherEmpName = anotherEmployee.getEmpName();
		String thisEmpName = this.getEmpName();

		int result = -anotherEmpName.compareTo(thisEmpName);
		if (result == 0) {
			String anotherEmpId = anotherEmployee.getEmpId();
			String thisEmpId = this.getEmpId();

			return -anotherEmpId.compareTo(thisEmpId);
		}

		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Employee other = (Employee) obj;
		return Objects.equals(empDepartment, other.empDepartment) && Objects.equals(empId, other.empId)
				&& Objects.equals(empPhoneNumber, other.empPhoneNumber);
	}

	@Override
	public String toString() {
		return empName + " || " + empId;
	}

}
