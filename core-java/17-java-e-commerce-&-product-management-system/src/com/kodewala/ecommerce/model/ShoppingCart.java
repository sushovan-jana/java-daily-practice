package com.kodewala.ecommerce.model;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import com.kodewala.ecommerce.exception.InsufficientStockException;
import com.kodewala.ecommerce.exception.InvalidQuantityException;
import com.kodewala.ecommerce.exception.ProductNotFoundException;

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
		
		/*
		 * If customer is giving quantity 0 or less than 0 then exception will rise
		 */
		if (cartItem.getQuantity() <= 0) {
			throw new InvalidQuantityException(" quantity should be greater than 0");
		}
		
		if (cartItem.getQuantity() > cartItem.getProduct().getQuantity()) {
			throw new InsufficientStockException(" available stock for your product " + cartItem.getProduct().getQuantity());
		}
		
		for (CartItem cItem : listOfCartItems) {
			if (cItem.getProduct().getProductId().equalsIgnoreCase(cartItem.getProduct().getProductId())) {
				int updatedQuantity = cItem.getProduct().getQuantity() + cartItem.getQuantity();
				if (updatedQuantity > cItem.getProduct().getQuantity()) {
					throw new InsufficientStockException(" total quantity exceeds available stock");
				}
				cItem.setQuantity(updatedQuantity);

				return;
			}
		}

		this.listOfCartItems.add(cartItem);
	}

	public void removeFromCart(String id) {
		boolean isRemoved = listOfCartItems.removeIf(i -> i.getProduct().getProductId().equalsIgnoreCase(id));
		if (!isRemoved) {
			throw new ProductNotFoundException(" product with id " + id + " not found in your cart!");
		}
	}

	public void increaseQuantity(String id) {

		for (CartItem existingItem : listOfCartItems) {
			if (existingItem.getProduct().getProductId().equalsIgnoreCase(id)) {
				if ((existingItem.getQuantity() + 1) > existingItem.getProduct().getQuantity()) {
					throw new InsufficientStockException("cannot add mroe, max stock reached");
				}
				
				existingItem.setQuantity(existingItem.getQuantity() + 1);
				System.out.println("quantity increased by one");
				return;
			}
		}
		
		throw new ProductNotFoundException("product with id " + id + " not exist");
	}

	public void decreaseQuantity(String id) {

		Iterator<CartItem> iterator = listOfCartItems.iterator();
		while (iterator.hasNext()) {
			CartItem existingItem = iterator.next();
			if (existingItem.getProduct().getProductId().equalsIgnoreCase(id)) {
				if (existingItem.getQuantity() - 1 <= 0) {
					iterator.remove();
					System.out.println("item removed from cart, as quantity reached to 0");

				} else {
					existingItem.setQuantity(existingItem.getQuantity() - 1);
					System.out.println("quantity decreased by 1");

				}
				
				return;
			}
		}
		
		throw new ProductNotFoundException("product with id " + id + " not found in cart");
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