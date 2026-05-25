package com.productorder.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Lazy;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.productorder.model.Product;

//@Service
public class OrderServiceImpl implements IOrderService{
	
    private RestClient restClient;
    //provide the application name
    private final String BASEURL = "http://product-catalog/product-service/v1/products"; 
  
	public OrderServiceImpl(@Qualifier("loadbalancedBuilder") @Lazy RestClient.Builder restClientBuilder) {
		super();
		//call the method of Builder interface
		this.restClient = restClientBuilder.build();
	}

	@Override
	public String placeOrder(int prodId) {
		//for requestparam
//		 http://localhost:8081/product-service/v1/products/productId?productId=2
		ResponseEntity<Product>  productEntity = restClient.get()
		  .uri(BASEURL.concat("/productId?productId={productId}"),prodId)	
		  .retrieve()
		  .toEntity(Product.class);
		Product product = productEntity.getBody(); 
		return product + "ordered successfully" ;
	}

	@Override
	public List<Product> getSortedProducts() {
		ResponseEntity<List<Product>>  productEntity = restClient.get()
				  .uri(BASEURL)	
				  .retrieve()
				  .toEntity(new ParameterizedTypeReference<List<Product>>() {});
		List<Product> products = productEntity.getBody();
		return products.stream()
//				       .sorted(Comparator.comparing(Product::getProductName))
				       .sorted((p1,p2)->p1.getProductName().compareTo(p2.getProductName()))
//				       .sorted((p1,p2)->Double.compare(p1.getPrice(), p2.getPrice()))
				       .toList();
		
		}

	@Override
	public List<Product> getByCategoryPrice(String category, double price) {
//		http://localhost:8081/product-service/v1/products/category/Electronics
		//get products by category
		ResponseEntity<List<Product>>  productEntity =
				restClient.get()
				  .uri(BASEURL.concat("/category/{category}"),category)	
				  .retrieve()
				  .toEntity(new ParameterizedTypeReference<List<Product>>() {});
		List<Product> products = productEntity.getBody();
		// if products.isEmpty throw exception
		// get the products where price is less than the given price, sort by price and print
		return products.stream()
		        .filter(product->product.getPrice()<price)
		        .sorted((p1,p2)->Double.compare(p1.getPrice(), p2.getPrice()))
			    .toList();
		
	}
	

}












