package com.kodewala.collection14;

import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;

public class Driver {
	public static void main(String[] args) {
		Product product1 = new Product("iPhone 15", "Electronics");
		Product product2 = new Product("Basmati Rice", "Groceries");
		Product product3 = new Product("Cotton Kurta", "Apparel");
		Product product4 = new Product("Wooden Study Table", "Furniture");
		Product product5 = new Product("Running Shoes", "Footwear");
		Product product6 = new Product("Basmati Rice", "Electronic");
		Product product7 = new Product("Running Shoes", "Fashion");
		
		Comparator<Product> comparator = (Product p1, Product p2) -> {
			System.out.println(" Comparing " + p1.productName + " with, " 
					+ p2.productName + " result : " 
					+ p1.productName.compareTo(p2.productName));
			int result = p1.productName.compareTo(p2.productName);
			if (result == 0) {
				result = p1.productType.compareTo(p2.productType);
			}
			return result;
		};
		
		Set<Product> products = new TreeSet<Product>(comparator);
		
		products.add(product1);
		products.add(product2);
		products.add(product3);
		products.add(product4);
		products.add(product5);
		products.add(product6);
		products.add(product7);
		
//		System.out.println(products);
		for (Product product : products) {
			System.out.println(product.productName + " -- " + product.productType);
		}

	}
}
