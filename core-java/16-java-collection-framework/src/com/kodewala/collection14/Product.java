package com.kodewala.collection14;

public class Product implements Comparable<Product> {
	String productName;
	String productType;
	
	public Product(String productName, String productType) {
		super();
		this.productName = productName;
		this.productType = productType;
	}

	@Override
	public int compareTo(Product anotherProduct) {
		String productName1 = this.productName;
		String productName2 = anotherProduct.productName;
		
		String productType1 = this.productType;
		String productType2 = anotherProduct.productType;
		
		int result = productName1.compareTo(productName2);
		/**
		 * If two values (product name) remain same
		 * then compare their type... and return the value / result
		 */
		if (result == 0) {
			return productType1.compareTo(productType2);
		}
		return result;
	}
	
}



