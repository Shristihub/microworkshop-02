package com.productorder.service;

import java.util.List;

import org.springframework.web.bind.annotation.PathVariable;

import com.productorder.model.Product;


public interface IOrderService {

	
	String placeOrder(@PathVariable int productId);
	List<Product> getSortedProducts();
	List<Product> getByCategoryPrice(String category,double price);
	
}
