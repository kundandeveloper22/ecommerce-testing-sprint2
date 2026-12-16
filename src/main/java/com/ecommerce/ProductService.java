package com.ecommerce;

import java.util.ArrayList;

public class ProductService {
	    private ArrayList<Product> products = new ArrayList<>();
	    private UserService userService;

	    public ProductService(UserService userService) {
	        this.userService = userService;
	        products.add(new Product(1, "Mobile", 15000));
	        products.add(new Product(2, "Laptop", 50000));
	        products.add(new Product(3, "Shoes", 2000));
	    }

	    // login ke bina products nahi dikhenge
	    public ArrayList<Product> getAllProducts() {
	        if (!userService.isLoggedIn()) {
	            return new ArrayList<>();
	        }
	        return products;
	    }

	    public Product searchProduct(String name) {
	        if (!userService.isLoggedIn()) {
	            return null;
	        }
	        for (Product p : products) {
	            if (p.getName().equalsIgnoreCase(name)) {
	                return p;
	            }
	        }
	        return null;
	    }

}
