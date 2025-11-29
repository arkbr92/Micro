package com.arunit;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(value="WELLCOME")
public interface FeignClientDemo {
	
		@GetMapping("/welcome")
		public String invokeWelcomeMsg();
		
	}


