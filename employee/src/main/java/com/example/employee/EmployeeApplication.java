package com.example.employee;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;


@SpringBootApplication
@EnableFeignClients
@EnableDiscoveryClient

public class EmployeeApplication {

	// @Bean
	// public WebClient bookWebClient() {
	// 	return WebClient.builder().build();
	// }

	

	public static void main(String[] args) {

		SpringApplication.run(EmployeeApplication.class, args);
	}

}
