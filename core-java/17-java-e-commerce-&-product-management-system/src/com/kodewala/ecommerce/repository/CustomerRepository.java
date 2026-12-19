package com.kodewala.ecommerce.repository;

import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import com.kodewala.ecommerce.model.Customer;

public class CustomerRepository {
	private List<Customer> listOfCustomers = new LinkedList<>();

	public List<Customer> getListOfCustomers() {
		return listOfCustomers;
	}

	public void setListOfCustomers(List<Customer> listOfCustomers) {
		this.listOfCustomers = listOfCustomers;
	}

	@Override
	public int hashCode() {
		return Objects.hash(listOfCustomers);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		return Objects.equals(listOfCustomers, this.listOfCustomers);
	}

	@Override
	public String toString() {
		return "CustomerManagement [listOfCustomers=" + listOfCustomers + "]";
	}
}
