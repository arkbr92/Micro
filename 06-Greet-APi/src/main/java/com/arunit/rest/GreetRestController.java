package com.arunit.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.arunit.client.WelcomeToFeignclient;

@RestController
public class GreetRestController {
	
	
	@Autowired
	private WelcomeToFeignclient feignclient;
	
	@Autowired
	private Environment env;
	
	
	@GetMapping("/greet")
	public String greet() {
		String invokeWelcomeMsg = feignclient.invokeWelcomeMsg();
		
		String property = env.getProperty("server.port");
		String msg="Good Mornning ArunIt("+property+ ")";
		return msg.concat(invokeWelcomeMsg);
	}

}
