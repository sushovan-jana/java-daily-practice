package com.kodewala.ecommerce.main;

import java.util.List;
import java.util.Scanner;
import com.kodewala.ecommerce.model.CartItem;
import com.kodewala.ecommerce.model.Customer;
import com.kodewala.ecommerce.model.Order;
import com.kodewala.ecommerce.model.Product;
import com.kodewala.ecommerce.service.CustomerManagement;
import com.kodewala.ecommerce.service.OrderManagement;
import com.kodewala.ecommerce.service.ProductManagement;

public class CustomerMenu {
	private Scanner scanner;
	private CustomerManagement customerMgmt;
	private ProductManagement productMgmt;
	private OrderManagement orderMgmt;
	private Customer currentCustomer;

	public CustomerMenu(Scanner scanner, CustomerManagement customerMgmt, ProductManagement productMgmt,
			OrderManagement orderMgmt) {
		this.scanner = scanner;
		this.customerMgmt = customerMgmt;
		this.productMgmt = productMgmt;
		this.orderMgmt = orderMgmt;
	}

	public void start() {
		while (true) {
			System.out.println("\n--- CUSTOMER MENU ---");
			if (currentCustomer != null) {
				System.out.println("Logged in: " + currentCustomer.getName() + " (" + currentCustomer.getId() + ")");
			}
			System.out.println("1. Register\n2. Login\n3. View Products\n4. Search Product\n5. Add Product to Cart");
			System.out.println(
					"6. View Cart\n7. Remove Product from Cart\n8. Place Order\n9. View My Orders\n10. Cancel Order\n11. Logout");
			System.out.print("Choose option: ");
			String choice = scanner.nextLine();

			if ("11".equals(choice)) {
				currentCustomer = null;
				break;
			}

			try {
				switch (choice) {
				case "1":
					System.out.print("Customer ID: ");
					String id = scanner.nextLine();
					System.out.print("Name: ");
					String name = scanner.nextLine();
					System.out.print("Email: ");
					String email = scanner.nextLine();
					System.out.print("Mobile: ");
					String mobile = scanner.nextLine();
					System.out.print("Address: ");
					String addr = scanner.nextLine();
					currentCustomer = new Customer(id, name, email, mobile, addr);
					customerMgmt.addCustomer(currentCustomer);
					System.out.println("Registered & logged in!");
					break;
				case "2":
					System.out.print("Enter Customer ID (e.g., CUST101): ");
					Customer found = customerMgmt.getCustomerById(scanner.nextLine());
					if (found != null) {
						currentCustomer = found;
						System.out.println("Welcome, " + currentCustomer.getName() + "!");
					} else {
						System.out.println("Customer not found.");
					}
					break;
				case "3":
					for (Product p : productMgmt.getAllProducts())
						System.out.println(p);
					break;
				case "4":
					System.out.println("Categories: " + productMgmt.getUniqueCategories());
					System.out.print("Search by (1) Name (2) Category (3) Brand (4) Price Range: ");
					String sType = scanner.nextLine();
					if ("1".equals(sType)) {
						System.out.print("Product Name: ");
						System.out.println(productMgmt.getProductByName(scanner.nextLine()));
					} else if ("2".equals(sType)) {
						System.out.print("Category: ");
						for (Product p : productMgmt.getProductsByCategory(scanner.nextLine()))
							System.out.println(p);
					} else if ("3".equals(sType)) {
						System.out.print("Brand: ");
						for (Product p : productMgmt.getProductsByBrand(scanner.nextLine()))
							System.out.println(p);
					} else if ("4".equals(sType)) {
						System.out.print("Min Price: ");
						int min = Integer.parseInt(scanner.nextLine());
						System.out.print("Max Price: ");
						int max = Integer.parseInt(scanner.nextLine());
						for (Product p : productMgmt.getProductsInPriceRange(min, max))
							System.out.println(p);
					}
					break;
				case "5":
				    if (!isLoggedIn()) break;
				    System.out.print("Enter Product Name: ");
				    Product prod = productMgmt.getProductByName(scanner.nextLine());
				    if (prod == null) { System.out.println("Product not found."); break; }
				    System.out.print("Quantity: ");
				    int qty = Integer.parseInt(scanner.nextLine());
				    currentCustomer.getCart().addToCart(new CartItem(prod, qty));
				    System.out.println("Added to cart! (Stock unchanged until payment)");
				    break;

				case "6":
					if (!isLoggedIn())
						break;
					currentCustomer.getCart().displayCart();
					break;
				case "7":
				    if (!isLoggedIn()) break;
				    System.out.print("Enter Product Name to remove: ");
				    Product prodToRemove = productMgmt.getProductByName(scanner.nextLine());
				    if (prodToRemove == null) { System.out.println("Product not found."); break; }
				    currentCustomer.getCart().removeFromCart(prodToRemove.getProductId());
				    System.out.println("Item removed from cart!");
				    break;

				case "8":
					if (!isLoggedIn())
						break;
					int total = currentCustomer.getCart().getFinalAmount();
					if (total == 0) {
						System.out.println("Cart is empty!");
						break;
					}
					System.out.println("Total Payable Amount: " + total);
					System.out.print("Enter payment amount to confirm order: ");
					int paid = Integer.parseInt(scanner.nextLine());
					Order order = orderMgmt.placeOrder(currentCustomer, paid);
					System.out.println("Payment received! Order placed & stock updated: " + order);
					break;
				case "9":
					if (!isLoggedIn())
						break;
					List<Order> myOrders = orderMgmt.getOrderByCustomerId(currentCustomer.getId());
					if (myOrders.isEmpty())
						System.out.println("No orders found.");
					else
						for (Order o : myOrders)
							System.out.println(o);
					break;
				case "10":
					if (!isLoggedIn())
						break;
					System.out.print("Enter Order ID to cancel: ");
					orderMgmt.cancelOrder(scanner.nextLine(), currentCustomer.getId());
					System.out.println("Order cancelled and stock restored!");
					break;
				default:
					System.out.println("Invalid option.");
				}
			} catch (Exception e) {
				System.out.println("Error: " + e.getMessage());
			}
		}
	}

	private boolean isLoggedIn() {
		if (currentCustomer == null) {
			System.out.println("Please Login (Option 2) or Register (Option 1) first!");
			return false;
		}
		return true;
	}
}
