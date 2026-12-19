package com.kodewala.ecommerce.model;

import java.util.List;
import java.util.Objects;

public class ShoppingCart {
	List<CartItem> listOfCartItems;
	private int finalAmount;
	
	public ShoppingCart(List<CartItem> listOfCartItems) {
		super();
		this.listOfCartItems = listOfCartItems;
	}

	public List<CartItem> getListOfCartItems() {
		return listOfCartItems;
	}

	public void setListOfCartItems(List<CartItem> listOfCartItems) {
		this.listOfCartItems = listOfCartItems;
	}
	
	public void addToCart(CartItem cartItem) {
		int countElement = countElement(cartItem);
		this.listOfCartItems.add(cartItem);
		
		this.finalAmount = cartItem.getTotalPrice() + (countElement
	}
	
	public int countElement(CartItem cartItem) {
		int tempPrice = 0;
		for (int i = 0; i < listOfCartItems.size(); i++) {
			if (listOfCartItems.contains(cartItem)) {
				tempPrice++;
			}
		}
		
		return tempPrice;
	}
	
	public int getFinalAmount() {
		finalAmount = 0;
		for (CartItem item : listOfCartItems) {
			int totalPrice = item.getTotalPrice();
			finalAmount = finalAmount + totalPrice;
		}
		
		return finalAmount;
	}

	@Override
	public int hashCode() {
		return Objects.hash(listOfCartItems);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		ShoppingCart other = (ShoppingCart) obj;
		return Objects.equals(listOfCartItems, other.listOfCartItems);
	}

	@Override
	public String toString() {
		return "ShoppingCart [listOfCartItems=" + listOfCartItems + "]";
	}

}
