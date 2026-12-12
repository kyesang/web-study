package com.study.lesson04;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@ConfigurationPropertiesScan
public class Lesson04Application {

	public static void main(String[] args) {
		SpringApplication.run(Lesson04Application.class, args);
	}
}
