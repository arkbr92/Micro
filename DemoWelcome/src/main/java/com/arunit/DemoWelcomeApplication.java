package com.arunit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class DemoWelcomeApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoWelcomeApplication.class, args);
	}

}
