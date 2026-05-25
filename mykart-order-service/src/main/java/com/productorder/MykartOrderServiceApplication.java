package com.productorder;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class MykartOrderServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(MykartOrderServiceApplication.class, args);
	}

}
