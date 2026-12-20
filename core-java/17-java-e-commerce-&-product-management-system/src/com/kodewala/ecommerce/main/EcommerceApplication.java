package com.kodewala.ecommerce.main;

import java.util.LinkedList;
import java.util.List;
import com.kodewala.ecommerce.model.CartItem;
import com.kodewala.ecommerce.model.Customer;
import com.kodewala.ecommerce.model.Order;
import com.kodewala.ecommerce.model.Product;
import com.kodewala.ecommerce.repository.OrderRepository;
import com.kodewala.ecommerce.service.OrderManagement;
import com.kodewala.ecommerce.service.ProductManagement;

public class EcommerceApplication {

    public static void main(String[] args) {
        // 1. Setup Products & Customers
        List<Product> productList = new LinkedList<>();
        Product p1 = new Product("P101", "iPhone 16", "Electronics", 79900, 15, "Apple");
        Product p2 = new Product("P102", "Galaxy S24", "Electronics", 74999, 20, "Samsung");
        productList.add(p1);
        productList.add(p2);
        ProductManagement productManagement = new ProductManagement(productList);

        List<Customer> customerList = new LinkedList<>();
        Customer c1 = new Customer("CUST101", "Aarav Sharma", "aarav@example.com", "9876543210", "12 MG Road, Bengaluru");
        customerList.add(c1);
        OrderManagement orderManagement = new OrderManagement(new OrderRepository(), productManagement);

        // 2. Add items to cart & view cart
        c1.getCart().addToCart(new CartItem(p1, 2)); // 2 iPhones
        c1.getCart().addToCart(new CartItem(p2, 1)); // 1 Galaxy S24
        c1.getCart().displayCart();

        // 3. Place Order (reduces stock & clears cart)
        Order order = orderManagement.placeOrder(c1);
        System.out.println("\nOrder Placed: " + order);
        System.out.println("Remaining iPhone 16 Stock (was 15): " + p1.getQuantity());
        System.out.println("Cart items after order: " + c1.getCart().getListOfCartItems().size());

        // 4. View Customer's Order History
        System.out.println("\nCustomer Order History:");
        for (Order o : orderManagement.getOrderByCustomerId("CUST101")) {
            System.out.println(o);
        }

        // 5. Cancel Order (restores stock)
        orderManagement.cancelOrder(order.getOrderId(), "CUST101");
        System.out.println("\nAfter Cancellation:");
        System.out.println("Order Status: " + order.getOrderStatus());
        System.out.println("Restored iPhone 16 Stock: " + p1.getQuantity());
    }
}
