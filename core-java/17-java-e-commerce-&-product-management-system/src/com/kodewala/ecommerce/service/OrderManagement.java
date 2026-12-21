package com.kodewala.ecommerce.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import com.kodewala.ecommerce.exception.InsufficientStockException;
import com.kodewala.ecommerce.exception.InvalidOrderException;
import com.kodewala.ecommerce.model.CartItem;
import com.kodewala.ecommerce.model.Customer;
import com.kodewala.ecommerce.model.Order;
import com.kodewala.ecommerce.model.Product;
import com.kodewala.ecommerce.model.ShoppingCart;
import com.kodewala.ecommerce.repository.OrderRepository;

public class OrderManagement {
	private OrderRepository orderRepository;
	private ProductManagement productManagement;
	private static int orderCounter = 10001;

	public OrderManagement(OrderRepository orderRepository, ProductManagement productManagement) {
		this.orderRepository = orderRepository;
		this.productManagement = productManagement;
	}

	public Order placeOrder(Customer customer, int paidAmount) {
		ShoppingCart cart = customer.getCart();
		List<CartItem> listOfCartItems = cart.getListOfCartItems();

		if (listOfCartItems.isEmpty()) {
			throw new InvalidOrderException("cannot place order as cart is empty");
		}
		
		int totalAmount = cart.getFinalAmount();
		if (paidAmount < totalAmount) {
			throw new InvalidOrderException("Payment failed! Paid amount (" + paidAmount + ") is less than total (" + totalAmount + ")");
		}

//		verify available stock for every item before deducting
		for (CartItem cItem : listOfCartItems) {
			Product product = productManagement.getProductById(cItem.getProduct().getProductId());
			if (product == null || cItem.getQuantity() > product.getQuantity()) {
				throw new InsufficientStockException(
						"insufficient stock for product " + cItem.getProduct().getProductName());
			}
		}

//		reduce product inventory quantity & make a snapshot copy of items
		List<CartItem> orderedItems = new ArrayList<>();
		for (CartItem item : listOfCartItems) {
			Product product = productManagement.getProductById(item.getProduct().getProductId());
			int remainingInStock = product.getQuantity() - item.getQuantity();
			productManagement.updateProductQuantity(product.getProductId(), remainingInStock);

			orderedItems.add(new CartItem(product, item.getQuantity()));

		}

//		create and save the order
		String orderId = "ORD" + orderCounter++;
		Order newOrder = new Order(orderId, customer.getId(), orderedItems, totalAmount, "PLACED", LocalDate.now());
		orderRepository.saveOrder(newOrder);

		cart.clearCart();
		return newOrder;
	}

	public Order getOrderById(String orderId) {
		for (Order order : orderRepository.getAllOrders()) {
			if (order.getOrderId().equalsIgnoreCase(orderId)) {
				return order;
			}
		}

		throw new InvalidOrderException("order with id " + orderId + " not exist");
	}

	public List<Order> getOrderByCustomerId(String customerId) {
		List<Order> listOfOrders = new ArrayList<>();
		for (Order order : orderRepository.getAllOrders()) {
			if (order.getCustomerId().equalsIgnoreCase(customerId)) {
				listOfOrders.add(order);
			}
		}

		return listOfOrders;
	}

//	view all the orders in the system
	public List<Order> getAllOrders() {
		return orderRepository.getAllOrders();
	}

//	cancel an order and restore the stock
	public void cancelOrder(String orderId, String customerId) {
		Order order = getOrderById(orderId);
		
		if (!order.getCustomerId().equalsIgnoreCase(customerId)) {
			throw new InvalidOrderException("you are not authorized to cancel this order");
		}
		
		if ("CANCELLED".equalsIgnoreCase(order.getOrderStatus())) {
			throw new InvalidOrderException("order " + orderId + " is already cancelled");
		}
		
		if ("DELIVERED".equalsIgnoreCase(order.getOrderStatus())) {
			throw new InvalidOrderException("order " + orderId + " already delivered");
		}
		
//		restore back to inventory
		for (CartItem item : order.getItems()) {
			Product product = productManagement.getProductById(item.getProduct().getProductId());
			if (product != null) {
				productManagement.updateProductQuantity(product.getProductId(), product.getQuantity() + item.getQuantity());
				
			}
		}
		
		order.setOrderStatus("CANCELLED");
		
	}
}
