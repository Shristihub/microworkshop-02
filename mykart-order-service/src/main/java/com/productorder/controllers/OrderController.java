package com.productorder.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.productorder.model.Product;
import com.productorder.service.IOrderService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/order-service/v1")
@RequiredArgsConstructor
public class OrderController {

	private final IOrderService orderService;
	
//	http://localhost:8082/order-service/v1/orders/productId/1

	@GetMapping("/orders/productId/{productId}")
	ResponseEntity<String> placeOrder(@PathVariable int productId) {
		return ResponseEntity.ok(orderService.placeOrder(productId));
	}

//	http://localhost:8082/order-service/v1/orders/products
	@GetMapping("/orders/products")
	ResponseEntity<List<Product>> viewSortedProducts() {
		return ResponseEntity.ok(orderService.getSortedProducts());
	}

//	http://localhost:8082/order-service/v1/orders/category/{Electronics}/price/{2000}
		
	@GetMapping("/orders/category/{category}/price/{price}")
	ResponseEntity<List<Product>> viewByCatandLesserPrice(@PathVariable String category, 
			@PathVariable double price) {
		return ResponseEntity.ok(orderService.getByCategoryPrice(category, price));
	}

}
