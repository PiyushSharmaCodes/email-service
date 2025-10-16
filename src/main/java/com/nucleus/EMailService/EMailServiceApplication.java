package com.nucleus.EMailService;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class EMailServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(EMailServiceApplication.class, args);
	}

}
