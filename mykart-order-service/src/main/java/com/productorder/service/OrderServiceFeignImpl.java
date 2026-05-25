package com.productorder.service;

import java.util.Comparator;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.productorder.feign.IProductFeignClient;
import com.productorder.model.Product;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderServiceFeignImpl implements IOrderService{
	
	//autowire feign interface and call the methods
    private final IProductFeignClient feignClient;
	
	@Override
	public String placeOrder(int productId) {
		ResponseEntity<Product> responseEntity = feignClient.getById(productId);
		Product product = responseEntity.getBody();
		return product.getProductName()+"ordered successfully";
	}

	@Override
	public List<Product> getSortedProducts() {
		ResponseEntity<List<Product>> responseEntity = feignClient.getAllProducts();
		List<Product> products = responseEntity.getBody();
		return products.stream()
				       .sorted(Comparator.comparing(Product::getProductName))
				       .toList();
	}

	@Override
	public List<Product> getByCategoryPrice(String category, double price) {
		ResponseEntity<List<Product>> responseEntity = feignClient.getByCategory(category);
		List<Product> products = responseEntity.getBody();
		// if products.isEmpty throw exception
		// get the products where price is less than the given price, sort by price and print
		return products.stream()
		        .filter(product->product.getPrice()<price)
		        .sorted((p1,p2)->Double.compare(p1.getPrice(), p2.getPrice()))
			    .toList();
	}

}
