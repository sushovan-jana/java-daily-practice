package com.kodewala.ecommerce.main;

import java.util.List;
import java.util.Scanner;
import com.kodewala.ecommerce.model.Admin;
import com.kodewala.ecommerce.model.Customer;
import com.kodewala.ecommerce.model.Order;
import com.kodewala.ecommerce.model.Product;
import com.kodewala.ecommerce.service.OrderManagement;
import com.kodewala.ecommerce.service.ProductManagement;

public class AdminMenu {
	private Scanner scanner;
	private Admin admin;
	private ProductManagement productMgmt;
	private OrderManagement orderMgmt;

	public AdminMenu(Scanner scanner, Admin admin, ProductManagement productMgmt, OrderManagement orderMgmt) {
		this.scanner = scanner;
		this.admin = admin;
		this.productMgmt = productMgmt;
		this.orderMgmt = orderMgmt;
	}

	public void start() {
		while (true) {
			System.out.println("\n--- ADMIN MENU ---");
			System.out.println("1. Add Product\n2. View Products\n3. Search Product\n4. Update Product");
			System.out.println("5. Delete Product\n6. View Customers\n7. View All Orders\n8. Exit");
			System.out.print("Choose option: ");
			String choice = scanner.nextLine();

			if ("8".equals(choice))
				break;

			try {
				switch (choice) {
				case "1":
					System.out.print("ID: ");
					String id = scanner.nextLine();
					System.out.print("Name: ");
					String name = scanner.nextLine();
					System.out.print("Category: ");
					String cat = scanner.nextLine();
					System.out.print("Price: ");
					int price = Integer.parseInt(scanner.nextLine());
					System.out.print("Quantity: ");
					int qty = Integer.parseInt(scanner.nextLine());
					System.out.print("Brand: ");
					String brand = scanner.nextLine();
					admin.addProduct(new Product(id, name, cat, price, qty, brand));
					System.out.println("Product added!");
					break;
				case "2":
					for (Product p : admin.viewAllProducts())
						System.out.println(p);
					break;
				case "3":
					System.out.print("Enter Product ID: ");
					Product found = admin.searchProductById(scanner.nextLine());
					System.out.println(found != null ? found : "Product not found.");
					break;
				case "4":
					System.out.print("Product ID: ");
					String pid = scanner.nextLine();
					System.out.print("Update (1) Price or (2) Quantity: ");
					if ("1".equals(scanner.nextLine())) {
						System.out.print("New Price: ");
						admin.updateProductPrice(pid, Integer.parseInt(scanner.nextLine()));
					} else {
						System.out.print("New Quantity: ");
						admin.updateProductQuantity(pid, Integer.parseInt(scanner.nextLine()));
					}
					System.out.println("Product updated!");
					break;
				case "5":
					System.out.print("Enter Product Name to delete: ");
					System.out.println(productMgmt.deleteProduct(scanner.nextLine()) ? "Deleted!" : "Not found.");
					break;
				case "6":
					for (Customer c : admin.getAllCustomers())
						System.out.println(c);
					break;
				case "7":
					List<Order> orders = orderMgmt.getAllOrders();
					if (orders.isEmpty())
						System.out.println("No orders yet.");
					else
						for (Order o : orders)
							System.out.println(o);
					break;
				default:
					System.out.println("Invalid option.");
				}
			} catch (Exception e) {
				System.out.println("Error: " + e.getMessage());
			}
		}
	}
}
