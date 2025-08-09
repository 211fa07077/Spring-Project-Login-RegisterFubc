package com.demo.SpringBootProjectDemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;

@SpringBootApplication
@EntityScan("model.ecommerce.category")
public class SpringBootProjectDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringBootProjectDemoApplication.class, args);
	}

}
