package com.kodewala.ecommerce.main;

import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;
import com.kodewala.ecommerce.model.Admin;
import com.kodewala.ecommerce.model.Customer;
import com.kodewala.ecommerce.model.Product;
import com.kodewala.ecommerce.repository.OrderRepository;
import com.kodewala.ecommerce.service.CustomerManagement;
import com.kodewala.ecommerce.service.OrderManagement;
import com.kodewala.ecommerce.service.ProductManagement;

public class EcommerceApplication {

    private static List<Product> products = new LinkedList<>();
    private static List<Customer> customers = new LinkedList<>();

    // Loads products and customers automatically when EcommerceApplication class is loaded
    static {
        products.add(new Product("P101", "iPhone 16", "Electronics", 79900, 15, "Apple"));
        products.add(new Product("P102", "Galaxy S24", "Electronics", 74999, 20, "Samsung"));
        products.add(new Product("P103", "Basmati Rice 5kg", "Groceries", 650, 50, "India Gate"));
        products.add(new Product("P104", "Air Max Running Shoes", "Footwear", 5499, 30, "Nike"));
        products.add(new Product("P105", "Ergonomic Office Chair", "Furniture", 8500, 10, "Green Soul"));
        products.add(new Product("P106", "Cotton Casual Shirt", "Apparel", 1499, 40, "Allen Solly"));
        products.add(new Product("P107", "Noise Cancelling Headphones", "Electronics", 19990, 12, "Sony"));

        customers.add(new Customer("CUST101", "Aarav Sharma", "aarav@example.com", "9876543210", "12 MG Road, Bengaluru"));
        customers.add(new Customer("CUST102", "Priya Patel", "priya@example.com", "9123456789", "45 Park Street, Kolkata"));
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ProductManagement productMgmt = new ProductManagement(products);
        CustomerManagement customerMgmt = new CustomerManagement(customers);
        OrderManagement orderMgmt = new OrderManagement(new OrderRepository(), productMgmt);
        Admin admin = new Admin("ADM101", "Karthik Nair", "karthik@admin.com", "9811223344", "14 Indiranagar, Bengaluru", customerMgmt, productMgmt);

        AdminMenu adminMenu = new AdminMenu(scanner, admin, productMgmt, orderMgmt);
        CustomerMenu customerMenu = new CustomerMenu(scanner, customerMgmt, productMgmt, orderMgmt);

        while (true) {
            System.out.println("\n=== MAIN MENU ===");
            System.out.println("1. Admin\n2. Customer\n3. Exit");
            System.out.print("Choose option: ");
            String choice = scanner.nextLine();

            if ("1".equals(choice)) {
                adminMenu.start();
            } else if ("2".equals(choice)) {
                customerMenu.start();
            } else if ("3".equals(choice)) {
                System.out.println("Exiting application. Goodbye!");
                break;
            } else {
                System.out.println("Invalid option. Try again.");
            }
        }
        scanner.close();
    }
}
