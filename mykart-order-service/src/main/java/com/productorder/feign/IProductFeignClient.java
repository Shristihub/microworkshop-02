package com.productorder.feign;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import com.productorder.model.Product;

//pass the name of the service(application name in yml) with which you want to communicate
@FeignClient(name="product-catalog")
public interface IProductFeignClient {

	//add method that are similar to the rest end points together with url pattern
	//same method signature
	//these are like proxies
	//the implemenation to make api call will be created during runtime
	// the urls help to call the restend points
	
	// http://product-catalog/product-service/v1/products
	@GetMapping("/product-service/v1/products")
	ResponseEntity<List<Product>> getAllProducts();
	
	@GetMapping("/product-service/v1/products/category/{category}")
	ResponseEntity<List<Product>> getByCategory(@PathVariable String category);
	
	@GetMapping("/product-service/v1/products/productId")
	ResponseEntity<Product> getById(@RequestParam int productId);
	
	
	
	
}
