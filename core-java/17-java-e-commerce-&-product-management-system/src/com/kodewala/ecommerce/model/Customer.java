package com.kodewala.ecommerce.model;

import com.kodewala.ecommerce.service.CustomerManagement;

public class Customer extends User {
	
	ShoppingCart cart;
	CustomerManagement customerManagement;
	
	public Customer() {
		super();
		
	}

	public Customer(String id, String name, String email, String mobileNumber, String address) {
		super(id, name, email, mobileNumber, address);
		this.cart = new ShoppingCart();
		this.customerManagement = new CustomerManagement();
		
	}
	
	
	
}
