package com.arunit.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.arunit.FeignClientDemo;


@RestController
public class GreetRestController {

	
	@Autowired
	private FeignClientDemo welcomeClient;
	
	@GetMapping("/greet")
	public String greet() {
		String welcomeMsg=welcomeClient.invokeWelcomeMsg();
		
		
		String msg="Welcome to GreetFeign ArunIt";
		return msg+welcomeMsg;
		
	}

}
