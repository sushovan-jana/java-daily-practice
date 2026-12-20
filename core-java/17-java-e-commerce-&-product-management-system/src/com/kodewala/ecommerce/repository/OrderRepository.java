package com.kodewala.ecommerce.repository;

import java.util.ArrayList;
import java.util.List;

import com.kodewala.ecommerce.model.Order;

public class OrderRepository {
	private List<Order> listOfOrders = new ArrayList<>();
	
	public void saveOrder(Order order) {
		listOfOrders.add(order);
	}
	
	public List<Order> getAllOrders() {
		return listOfOrders;
	}
}
