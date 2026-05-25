package com.productcatalog.util;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Component;

import com.productcatalog.model.Product;

@Component
public class ProductUtil {

	
	public List<Product> showProducts(){
		return Arrays.asList(
				new Product("Mobile", 1, 20000,"Electronics"),
				new Product("Speaker", 2, 2000,"Electronics"),
				new Product("Pen", 3, 200,"Stationary"),
				new Product("Water bottle", 4, 180,"Sports"),
				new Product("Microphone", 5, 20000,"Electronics")
				);
	}
	
}
