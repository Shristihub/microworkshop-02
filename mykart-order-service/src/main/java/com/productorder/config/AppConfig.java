package com.productorder.config;

import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.web.client.RestClient;

@Configuration
public class AppConfig {

	
	// add a bean definition to creat a reference of RestClient.Builder 
	//getting a reference of - restclient builder
	// this is a loadbalanced client - to pick up one instance of the other service
	@Bean
	@LoadBalanced
	RestClient.Builder loadbalancedBuilder(){
		return  RestClient.builder();
	}
	// spring eureka internally uses spring loadbalancer
	//cannot recognize localhost. so create a bean for registering in eureka
	@Bean
	@Primary
	RestClient.Builder builder(){
		return  RestClient.builder();
	}
}
