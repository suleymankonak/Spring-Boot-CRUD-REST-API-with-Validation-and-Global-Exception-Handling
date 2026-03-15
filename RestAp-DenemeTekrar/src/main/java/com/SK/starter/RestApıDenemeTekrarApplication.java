package com.SK.starter;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;


@EntityScan(basePackages = "com.SK")
@EnableJpaRepositories(basePackages = "com.SK.repository")
@ComponentScan(basePackages = "com.SK")
@SpringBootApplication
public class RestApıDenemeTekrarApplication {

	public static void main(String[] args) {
		SpringApplication.run(RestApıDenemeTekrarApplication.class, args);
	}

}
