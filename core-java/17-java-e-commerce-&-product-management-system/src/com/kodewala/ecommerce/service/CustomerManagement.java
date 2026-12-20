package com.kodewala.ecommerce.service;

import java.util.List;
import com.kodewala.ecommerce.exception.CustomerNotFoundException;
import com.kodewala.ecommerce.model.Customer;
import com.kodewala.ecommerce.repository.CustomerRepository;

public class CustomerManagement {

	CustomerRepository customerRepository;

	public CustomerManagement(List<Customer> listOfCustomers) {
		super();
		this.customerRepository = new CustomerRepository();
		customerRepository.saveAllCustomers(listOfCustomers);
	}

	public CustomerManagement(CustomerRepository customerRepository) {
		super();
		this.customerRepository = customerRepository;
	}

//	fetch all the customers 
	public List<Customer> getAllCustomers() {
		List<Customer> listOfCustomers = (List<Customer>) customerRepository.getMapOfCustomers().values();
		return listOfCustomers;
	}


//	 search customer by customer id
	public Customer getCustomerById(String custmerId) {

		Customer customer = customerRepository.getMapOfCustomers().get(custmerId.toUpperCase());
		if (customer == null) {
			throw new CustomerNotFoundException("customer with id " + custmerId + " not found");
		}
		
		return customer;
	}

//	add new customer
	public void addCustomer(Customer customer) {
		customerRepository.saveCustomer(customer);
	}

	public void updateCustomerAddress(String id, String address) {
		Customer customerById = getCustomerById(id);
		customerById.setAddress(address);
	}

	public Customer getCustomerDetails(String id) {
		Customer customer = getCustomerById(id);
		return customer;
	}
}
