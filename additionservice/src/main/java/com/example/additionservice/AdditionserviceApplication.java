package com.example.additionservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class AdditionserviceApplication {

	public static void main(String[] args) {
		SpringApplication.run(AdditionserviceApplication.class, args);
	}

}
