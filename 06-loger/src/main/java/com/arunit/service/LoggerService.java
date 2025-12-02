package com.arunit.service;

import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class LoggerService {
	
	public void saveUser() {
		log.trace("this is trace msg");
		log.debug("this is Debug msg");
		log.info("this is info msg");
		log.warn("this is info Warn msg");
		log.error("this is info error msg");
	}
	

}
