package com.kodewala.ecommerce.repository;

import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import com.kodewala.ecommerce.model.Product;

public class ProductRepository {
	private  List<Product> listOfProducts = new LinkedList<>();

	public ProductRepository(List<Product> listOfProducts) {
		super();
		this.listOfProducts = listOfProducts;
	}

	public List<Product> getListOfProducts() {
		return listOfProducts;
	}

	public void setListOfProducts(List<Product> listOfProducts) {
		this.listOfProducts = listOfProducts;
	}
	
	public void setSingleProduct(Product product) {
		listOfProducts.add(product);
	}

	@Override
	public int hashCode() {
		return Objects.hash(listOfProducts);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		return Objects.equals(listOfProducts, this.listOfProducts);
	}

	@Override
	public String toString() {
		return "ProductRepository [listOfProducts=" + listOfProducts + "]";
	}

}
