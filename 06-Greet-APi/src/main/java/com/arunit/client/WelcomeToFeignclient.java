package com.arunit.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name="Welcome-APi")
public interface WelcomeToFeignclient {
	
	@GetMapping("/welcome")
	public String invokeWelcomeMsg();

}
