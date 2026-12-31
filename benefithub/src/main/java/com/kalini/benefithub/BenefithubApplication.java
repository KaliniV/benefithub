package com.kalini.benefithub;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class BenefithubApplication {

	public static void main(String[] args) {
		SpringApplication.run(BenefithubApplication.class, args);
	}

}
