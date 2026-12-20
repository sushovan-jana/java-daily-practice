package com.kodewala.ecommerce.model;

import java.util.List;
import com.kodewala.ecommerce.service.CustomerManagement;
import com.kodewala.ecommerce.service.ProductManagement;

public class Admin extends User {

	private CustomerManagement customerManagement;
	private ProductManagement productManagement;

	public Admin() {
		super();

	}

	
	public Admin(String id, String name, String email, String mobileNumber, String address, CustomerManagement customerManagement, ProductManagement productManagement) {
		super(id, name, email, mobileNumber, address);
		this.customerManagement = customerManagement;
		this.productManagement = productManagement;
	}


	// get all the customers present in repo
	public List<Customer> getAllCustomers() {
		return customerManagement.getAllCustomers();
	}

//	get customer object searched by ID
	public Customer getCustomerById(String custmerId) {
		return customerManagement.getCustomerById(custmerId);
	}

//	adming can add a new product
	public void addProduct(Product product) {
		productManagement.setSingleProduct(product);
	}

//	admin can view all products
	public List<Product> viewAllProducts() {
		return productManagement.getAllProducts();
	}

//	search product by ID
	public Product searchProductById(String id) {
		return productManagement.getProductById(id);
	}

//	search products by category
	public List<Product> searchProductByCategory(String category) {
		return productManagement.getProductsByCategory(category);
	}

//	update price (it will be performed only by Admin user)
	public void updateProductPrice(String id, int price) {
		productManagement.updateProductPrice(id, price);
	}

//	update quantity (it will be performed only by Admin user)
	public void updateProductQuantity(String id, int quantity) {
		productManagement.updateProductQuantity(id, quantity);
	}
	
	public boolean deleteProduct(String name) {
		boolean deleteProduct = productManagement.deleteProduct(name);
		return deleteProduct;
	}

}
