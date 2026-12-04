package com.kodewala.collection6;

public class Employee {
	String empFirstName;
	String empLastName;
	String contactNumber;

	public Employee() {

	}

	public Employee(String empFirstName, String empLastName, String contactNumber) {
		super();
		this.empFirstName = empFirstName;
		this.empLastName = empLastName;
		this.contactNumber = contactNumber;
	}

	public String getEmpFirstName() {
		return empFirstName;
	}

	public void setEmpFirstName(String empFirstName) {
		this.empFirstName = empFirstName;
	}

	public String getEmpLastName() {
		return empLastName;
	}

	public void setEmpLastName(String empLastName) {
		this.empLastName = empLastName;
	}

	public String getContactNumber() {
		return contactNumber;
	}

	public void setContactNumber(String contactNumber) {
		this.contactNumber = contactNumber;
	}

	@Override
	public boolean equals(Object anEmp) {
		Employee employee = (Employee) anEmp;
		return employee.empFirstName.equals(this.empFirstName) & employee.empLastName.equals(this.empLastName)
				& employee.contactNumber.equals(this.contactNumber);
	}

	@Override
	public int hashCode() {
		return this.empFirstName.hashCode() + this.empLastName.hashCode() + this.contactNumber.hashCode();
	}

}
