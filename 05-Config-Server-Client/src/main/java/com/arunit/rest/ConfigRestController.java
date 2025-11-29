package com.arunit.rest;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ConfigRestController {
	
	@Value("${msg}")
	private String msg;
	
	@GetMapping("/greet")
	public String getWelcomeMsg() {
		return msg;
		
	}

}
