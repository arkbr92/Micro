package com.arunit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.arunit.service.LoggerService;
import com.arunit.service.ReportService;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext run = SpringApplication.run(Application.class, args);
		LoggerService bean = run.getBean(LoggerService.class);
		bean.saveUser();
		ReportService bean2 = run.getBean(ReportService.class);
		bean2.generateReport();
		
	}

}
