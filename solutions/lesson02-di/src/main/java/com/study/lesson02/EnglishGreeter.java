package com.study.lesson02;

import org.springframework.stereotype.Component;

@Component
public class EnglishGreeter implements Greeter {

	@Override
	public String greet(String name) {
		return "Hello, " + name;
	}
}
