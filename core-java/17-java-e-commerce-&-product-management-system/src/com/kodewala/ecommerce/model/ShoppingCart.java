package com.kodewala.ecommerce.model;

import java.awt.color.ICC_ColorSpace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ShoppingCart {

	private List<CartItem> listOfCartItems = new ArrayList<>();

	public ShoppingCart() {
		super();
	}

	public ShoppingCart(List<CartItem> listOfCartItems) {
		this.listOfCartItems = new ArrayList<>(listOfCartItems);
	}

	public List<CartItem> getListOfCartItems() {
		return listOfCartItems;
	}

	public void addToCart(CartItem cartItem) {
		/*
		 * 1. Traverse the List<CartItem> 2. Search existing cartItem's ID present in
		 * the list is same as what customer is adding to his/her cart. 3. If ID is not
		 * same then normally add to the List<CartItem> 4. Or, if already present and
		 * still customer trying to add same product then just update quantity.
		 */
		for (CartItem cItem : listOfCartItems) {
			if (cItem.getProduct().getProductId().equalsIgnoreCase(cartItem.getProduct().getProductId())) {
				int updatedQuantity = cItem.getProduct().getQuantity() + cartItem.getProduct().getQuantity();
				cItem.setQuantity(updatedQuantity);

				return;
			}
		}

		this.listOfCartItems.add(cartItem);
	}

	public void removeFromCart(CartItem cartItem) {
		Iterator<CartItem> iterator = listOfCartItems.iterator();
		while (iterator.hasNext()) {
			if (iterator.next().getProduct().getProductId().equalsIgnoreCase(cartItem.getProduct().getProductId())) {
				iterator.remove();

				return;
			}
		}

		System.out.println(" CartItem " + cartItem.getProduct().getProductName());

	}

	public void increaseQuantity(String id) {

		Iterator<CartItem> iterator = listOfCartItems.iterator();
		while (iterator.hasNext()) {
			CartItem existingItem = iterator.next();

			if (existingItem.getProduct().getProductId().equalsIgnoreCase(id)) {
				existingItem.setQuantity(existingItem.getQuantity() + 1);
				System.out.println("Quantity increased successfully!");

				return;
			}
		}

		System.out.println("PRODUCT WITH ID " + id + " NOT AVAILABLE!");
	}

	public void decreaseQuantity(String id) {

		Iterator<CartItem> iterator = listOfCartItems.iterator();
		while (iterator.hasNext()) {
			CartItem existingItem = iterator.next();

			if (existingItem.getProduct().getProductId().equalsIgnoreCase(id)) {
				existingItem.setQuantity(existingItem.getQuantity() - 1);
				System.out.println("Quantity decreased successfully!");

				return;
			}
		}

		System.out.println("PRODUCT WITH ID " + id + " NOT AVAILABLE!");
	}

	public void displayCart() {

	    System.out.println("<<--- SHOPPING CART --->>");

	    if (listOfCartItems.isEmpty()) {
	        System.out.println("Your shopping cart is empty!");
	        return;
	    }

	    System.out.printf("%-12s %-25s %-10s %-10s %-10s%n",
	            "PRODUCT ID", "PRODUCT NAME", "PRICE", "QUANTITY", "TOTAL");

	    for (CartItem currentItem : listOfCartItems) {

	        System.out.printf("%-12s %-25s %-10d %-10d %-10d%n",
	                currentItem.getProduct().getProductId(),
	                currentItem.getProduct().getProductName(),
	                currentItem.getProduct().getPrice(),
	                currentItem.getQuantity(),
	                currentItem.getTotalPrice());
	    }

	    System.out.println("-----------------------------------------------");
	    System.out.println("CART TOTAL: " + getFinalAmount());
	}
	
	public void clearCart() {
		listOfCartItems.clear();
		System.out.println(" CART ITEMS HAS BEEN REMOVED");

	}

	public int getFinalAmount() {
		int total = 0;

		for (CartItem item : listOfCartItems) {
			total += item.getTotalPrice();
		}

		return total;
	}

	@Override
	public String toString() {
		return "ShoppingCart [listOfCartItems=" + listOfCartItems + "]";
	}
}