package com.productcatalog.controllers;

import java.util.List;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.productcatalog.model.Product;
import com.productcatalog.service.IProductService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/product-service/v1")
@RequiredArgsConstructor
public class ProductController {

	private final IProductService productService;

	// http://localhost:8081/product-service/v1/products
	@GetMapping("/products")
	ResponseEntity<List<Product>> getAllProducts() {
		List<Product> products = productService.getAllProducts();
		return ResponseEntity.ok(products);

	}

//    http://localhost:8081/product-service/v1/products/category/Electronics
	@GetMapping("/products/category/{category}")
	ResponseEntity<List<Product>> getByCategory(@PathVariable String category) {
		List<Product> products = productService.getByCategory(category);
		return ResponseEntity.status(HttpStatus.OK).body(products);
	}

//    http://localhost:8081/product-service/v1/products/price/2000
	@GetMapping("/products/price/{cost}")
	ResponseEntity<List<Product>> getByLesserPrice(@PathVariable("cost") double price) {
		List<Product> products = productService.getByLesserPrice(price);
		HttpHeaders headers = new HttpHeaders();
		headers.add("info", "Getting products by price");
		headers.add("desc", "API to get products by price");
		return ResponseEntity.status(HttpStatus.OK).headers(headers).body(products);
	}

//    http://localhost:8081/product-service/v1/products/productId?productId=2
	@GetMapping("/products/productId")
	ResponseEntity<Product> getById(@RequestParam int productId) {
		Product product = productService.getById(productId);
		return ResponseEntity.ok(product);

	}

}
