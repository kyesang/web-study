package com.study.lesson04;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InfoController {

	private final StudyProperties properties;
	private final String greeting;

	public InfoController(StudyProperties properties, @Value("${study.greeting:안녕하세요}") String greeting) {
		this.properties = properties;
		this.greeting = greeting;
	}

	@GetMapping("/info")
	public StudyProperties info() {
		return properties;
	}

	@GetMapping("/greeting")
	public String greeting() {
		return greeting;
	}
}
