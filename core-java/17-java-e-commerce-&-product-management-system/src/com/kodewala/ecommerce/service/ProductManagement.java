package com.kodewala.ecommerce.service;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import com.kodewala.ecommerce.model.Product;
import com.kodewala.ecommerce.repository.ProductRepository;

public class ProductManagement {
	ProductRepository productRepository;

	public ProductManagement(List<Product> listOfProducts) {
		super();
		this.productRepository = new ProductRepository(listOfProducts);
	}

	public ProductManagement(ProductRepository productRepository) {
		super();
		this.productRepository = productRepository;
	}

//	get all the products
	public List<Product> getAllProducts() {
		List<Product> listOfProducts = productRepository.getListOfProducts();
		return listOfProducts;
	}

//	set products to repo
	public void setProductsToRepo(List<Product> listOfProducts) {
		productRepository.setListOfProducts(listOfProducts);
	}

	// search products by brand and store in a list and return that list
	public List<Product> getProductsByBrand(String brandName) {
		List<Product> listOfProductsFilteredByBrand = new LinkedList<>();
		List<Product> allProducts = getAllProducts();

		for (Product p : allProducts) {
			if (p.getBrand().equalsIgnoreCase(brandName)) {
				listOfProductsFilteredByBrand.add(p);
			}
		}

		return listOfProductsFilteredByBrand;
	}

//	search products by category and store in a list and return the list
	public List<Product> getProductsByCategory(String category) {
		List<Product> listOfProductsFilteredByCategory = new LinkedList<>();
		List<Product> allProducts = getAllProducts();

		for (Product p : allProducts) {
			if (p.getCategory().equalsIgnoreCase(category)) {
				listOfProductsFilteredByCategory.add(p);
			}
		}
		return listOfProductsFilteredByCategory;
	}

//	search prducts in a range and store in a list and return 
	public List<Product> getProductsInPriceRange(int minimumPrice, int maximumPrice) {
		List<Product> listOfProductsInPriceRange = new LinkedList<>();
		List<Product> allProducts = getAllProducts();
		for (Product p : allProducts) {
			int price = p.getPrice();
			if (price >= minimumPrice && price <= maximumPrice) {
				listOfProductsInPriceRange.add(p);
			}
		}

		return listOfProductsInPriceRange;
	}

//	search product by id
	public Product getProductById(String id) {
		List<Product> allProducts = getAllProducts();
		for (Product p : allProducts) {
			if (p.getProductId().equalsIgnoreCase(id)) {
				return p;
			}
		}

		return null;
	}

	// Search by product name (supports partial & case-insensitive match)
	public Product getProductByName(String name) {
		List<Product> allProducts = getAllProducts();
		for (Product p : allProducts) {
			if (p.getProductName().toLowerCase().contains(name.trim().toLowerCase())) {
				return p;
			}
		}
		return null;
	}


//	update the product price this is available for admin user
	public void updateProductPrice(String id, int price) {
		List<Product> allProducts = getAllProducts();
		for (Product p : allProducts) {
			if (p.getProductId().equalsIgnoreCase(id)) {
				p.setPrice(price);
			}
		}
	}

//	update the product price this is available for admin user
	public void setSingleProduct(Product product) {
		List<Product> listOfProducts = productRepository.getListOfProducts();
		listOfProducts.add(product);
	}

	public void updateProductQuantity(String id, int quantity) {
		List<Product> allProducts = getAllProducts();
		for (Product p : allProducts) {
			if (p.getProductId().equalsIgnoreCase(id)) {
				p.setQuantity(quantity);
			}
		}
	}

	public boolean deleteProduct(String name) {
		List<Product> allProducts = getAllProducts();
		Iterator<Product> iterator = allProducts.iterator();
		while (iterator.hasNext()) {
			Product p = iterator.next();
			if (p.getProductName().equalsIgnoreCase(name)) {
				iterator.remove();
				return true;
			}

		}

		return false;
	}

	public java.util.Set<String> getUniqueCategories() {
		java.util.Set<String> categories = new java.util.HashSet<>();
		for (Product p : getAllProducts()) {
			categories.add(p.getCategory());
		}
		return categories;
	}

}
