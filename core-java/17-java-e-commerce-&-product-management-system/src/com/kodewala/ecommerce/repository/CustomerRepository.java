package com.kodewala.ecommerce.repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import com.kodewala.ecommerce.model.Customer;

public class CustomerRepository {
	private Map<String, Customer> customerMap = new HashMap<>();

	public Map<String, Customer> getMapOfCustomers() {
		return customerMap;
	}

	public void saveAllCustomers(List<Customer> listOfCustomers) {
		for (Customer c : listOfCustomers) {
			saveCustomer(c);
		}
	}

	public void saveCustomer(Customer c) {
		customerMap.put(c.getId().toUpperCase(), c);
		
	}

}
