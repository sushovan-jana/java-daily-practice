package com.kodewala.ecommerce.model;

public class CartItem {
	Product product;
	private int totalPrice;

	public CartItem(Product product) {
		super();
		int calculatedPrice = product.getPrice() * product.getQuantity();
		this.totalPrice = calculatedPrice;
	}

	public int getTotalPrice() {
		return totalPrice;
	}

	public void setTotalPrice(int totalPrice) {
		this.totalPrice = totalPrice;
	}

}
