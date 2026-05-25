package com.productcatalog.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.productcatalog.model.Product;
import com.productcatalog.util.ProductUtil;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements IProductService {

	private final ProductUtil productUtil;

	@Override
	public List<Product> getAllProducts() {
		return productUtil.showProducts();
	}
//    Predicate<Product> pred = product->product.getCategory().equals("electronics");
	
	@Override
	public List<Product> getByCategory(String category) {
		List<Product> products = productUtil.showProducts();
		List<Product> productsByCategory = 	products.stream()
			        .filter(product->product.getCategory().equalsIgnoreCase(category))
					.toList();	
		return productsByCategory;
	}

	@Override
	public List<Product> getByLesserPrice(double price) {
		return productUtil.showProducts().stream()
			        .filter(product->product.getPrice()<price)
					.toList();	
	}

	@Override
	public Product getById(int productId) {
		List<Product> products = productUtil.showProducts();
//		Optional<Product> productopt =  products.stream()
//		     .filter(product->product.getProductId()==productId)
//		     .findFirst();
//		if(productopt.isPresent()) {
//			Product product = productopt.get();
//		    return product;
//		}
		return products.stream()
	     .filter(product->product.getProductId()==productId)
	     .findFirst()
	     .orElseThrow(()-> new RuntimeException("invalid id"));
	}

}









