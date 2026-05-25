package com.productcatalog.service;

import java.util.List;

import com.productcatalog.model.Product;

public interface IProductService {
	
	List<Product> getAllProducts();
	List<Product> getByCategory(String category);
	List<Product> getByLesserPrice(double price);
	Product getById(int productId);
}
