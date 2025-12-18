package com.example.saasboilerplate;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class SaasBoilerplateApplication {

	public static void main(String[] args) {
		SpringApplication.run(SaasBoilerplateApplication.class, args);
	}

}
