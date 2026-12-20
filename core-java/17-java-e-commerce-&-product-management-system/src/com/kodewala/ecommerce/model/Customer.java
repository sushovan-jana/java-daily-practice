package com.kodewala.ecommerce.model;


public class Customer extends User {
	
	private ShoppingCart cart;
	
	public Customer() {
		super();
		this.cart = new ShoppingCart();
		
	}

	public Customer(String id, String name, String email, String mobileNumber, String address) {
		super(id, name, email, mobileNumber, address);
		this.cart = new ShoppingCart();
		
	}

	public ShoppingCart getCart() {
		return cart;
	}

	public void setCart(ShoppingCart cart) {
		this.cart = cart;
	}
	
	
	
	
	
}
