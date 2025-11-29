package com.arunit;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WelcomeRestComtroller {
	@Autowired
	private Environment env;
	
	@GetMapping("/welcome")
	public String welcome() {
		String port=env.getProperty("server.port");
		
		String msg = "Welcome to ArunIt("+port+")";
		return msg;
	}

}
