package com.kodewala.ecommerce.service;

import java.util.List;
import com.kodewala.ecommerce.model.Customer;
import com.kodewala.ecommerce.repository.CustomerRepository;

public class CustomerManagement {

	CustomerRepository customerRepository;

	public CustomerManagement(List<Customer> listOfCustomers) {
		super();
		this.customerRepository = new CustomerRepository();
		customerRepository.setListOfCustomers(listOfCustomers);
	}

	public CustomerManagement(CustomerRepository customerRepository) {
		super();
		this.customerRepository = customerRepository;
	}

//	fetch all the customers 
	public List<Customer> getAllCustomers() {
		List<Customer> listOfCustomers = customerRepository.getListOfCustomers();
		return listOfCustomers;
	}

	public void setCustomers(List<Customer> listOfCustomers) {
		customerRepository.setListOfCustomers(listOfCustomers);
	}

//	 search customer by customer id
	public Customer getCustomerById(String custmerId) {

		List<Customer> allCustomers = getAllCustomers();
		for (Customer c : allCustomers) {
			String id = c.getId();
			if (custmerId.equalsIgnoreCase(id)) {
				return c;
			}
		}

		return null;
	}

//	add new customer
	public void addCustomer(Customer customer) {
		List<Customer> listOfCustomers = customerRepository.getListOfCustomers();
		listOfCustomers.add(customer);
	}

	public void updateCustomerAddress(String id, String address) {
		List<Customer> listOfCustomers = customerRepository.getListOfCustomers();
		for (Customer c : listOfCustomers) {
			if (c.getId().equalsIgnoreCase(id)) {
				c.setAddress(address);
			}
		}

		customerRepository.setListOfCustomers(listOfCustomers);
	}

	public Customer getCustomerDetails(String id) {
		List<Customer> allCustomers = getAllCustomers();
		for (Customer c : allCustomers) {
			if (c.getId().equalsIgnoreCase(id)) {
				return c;
			}
		}

		return null;
	}
}
