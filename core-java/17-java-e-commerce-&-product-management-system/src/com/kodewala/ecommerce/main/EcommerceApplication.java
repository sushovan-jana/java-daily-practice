package com.kodewala.ecommerce.main;

import java.util.LinkedList;
import java.util.List;
import com.kodewala.ecommerce.model.Admin;
import com.kodewala.ecommerce.model.CartItem;
import com.kodewala.ecommerce.model.Customer;
import com.kodewala.ecommerce.model.Product;
import com.kodewala.ecommerce.model.ShoppingCart;
import com.kodewala.ecommerce.service.CustomerManagement;
import com.kodewala.ecommerce.service.ProductManagement;

public class EcommerceApplication {
	public static void main(String[] args) {
//		creating all product objects
		Product product1 = new Product("P101", "iPhone 16", "Electronics", 79900, 15, "Apple");
		Product product2 = new Product("P102", "Galaxy S24", "Electronics", 74999, 20, "Samsung");
		Product product3 = new Product("P103", "Basmati Rice 5kg", "Groceries", 650, 50, "India Gate");
		Product product4 = new Product("P104", "Air Max Running Shoes", "Footwear", 5499, 30, "Nike");
		Product product5 = new Product("P105", "Ergonomic Office Chair", "Furniture", 8500, 10, "Green Soul");
		Product product6 = new Product("P106", "Cotton Casual Shirt", "Apparel", 1499, 40, "Allen Solly");
		Product product7 = new Product("P107", "Noise Cancelling Headphones", "Electronics", 19990, 12, "Sony");
		
//		container to store the porducts
		List<Product> productList = new LinkedList<>();
		productList.add(product1);
		productList.add(product2);
		productList.add(product3);
		productList.add(product4);
		productList.add(product5);
		productList.add(product6);
		productList.add(product7);
		
//		this will help to store the productList in Repository
		ProductManagement productManagement = new ProductManagement(productList);
		
//		customers
		Customer customer1 = new Customer("CUST101", "Aarav Sharma", "aarav.sharma@example.com", "9876543210",
				"12 MG Road, Bengaluru");
		Customer customer2 = new Customer("CUST102", "Priya Patel", "priya.patel@example.com", "9123456789",
				"45 Park Street, Kolkata");
		Customer customer3 = new Customer("CUST103", "Rohan Verma", "rohan.verma@example.com", "9988776655",
				"78 Linking Road, Mumbai");
		Customer customer4 = new Customer("CUST104", "Sneha Reddy", "sneha.reddy@example.com", "9001122334",
				"23 Jubilee Hills, Hyderabad");
		Customer customer5 = new Customer("CUST105", "Vikram Singh", "vikram.singh@example.com", "9445566778",
				"89 Connaught Place, New Delhi");
		Customer customer6 = new Customer("CUST106", "Ananya Das", "ananya.das@example.com", "9332211001",
				"10 Salt Lake, Kolkata");
		
//		storing customers in a container
		List<Customer> customerList = new LinkedList<>();
		customerList.add(customer1);
		customerList.add(customer2);
		customerList.add(customer3);
		customerList.add(customer4);
		customerList.add(customer5);
		customerList.add(customer6);

		CustomerManagement customerManagement = new CustomerManagement(customerList);

		Admin admin1 = new Admin("ADM101", "Karthik Nair", "karthik.nair@admin.com", "9811223344",
				"14 Indiranagar, Bengaluru", customerManagement, productManagement);
		Admin admin2 = new Admin("ADM102", "Meera Joshi", "meera.joshi@admin.com", "9822334455",
				"22 Ballygunge, Kolkata", customerManagement, productManagement);
		Admin admin3 = new Admin("ADM103", "Siddharth Malhotra", "siddharth.m@admin.com", "9833445566",
				"56 Bandra West, Mumbai", customerManagement, productManagement);
		Admin admin4 = new Admin("ADM104", "Divya Menon", "divya.menon@admin.com", "9844556677",
				"9 Banjara Hills, Hyderabad", customerManagement, productManagement);

		CartItem cartItem1 = new CartItem(product1, 2);
//		int totalPrice = cartItem1.getTotalPrice();
//		System.out.println(" total price " + totalPrice);
		
		CartItem cartItem2 = new CartItem(product1, 4);
		
		ShoppingCart cart = new ShoppingCart();
		cart.addToCart(cartItem1);
		cart.addToCart(cartItem2);
		
		List<CartItem> listOfCartItems = cart.getListOfCartItems();

		System.out.println(" Final amount : " + cart.getFinalAmount());

		System.out.println(listOfCartItems.size());

		

	}
}
