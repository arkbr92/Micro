package com.arunit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients(basePackages = "com.arunit")
public class DemoGreetApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoGreetApplication.class, args);
	}

}
