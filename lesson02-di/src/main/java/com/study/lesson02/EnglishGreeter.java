package com.study.lesson02;

import org.springframework.stereotype.Component;

/**
 * TODO 1. 스프링 빈으로 등록하세요. (@Component)
 * TODO 2. greet("Kim") -> "Hello, Kim"
 */
@Component
public class EnglishGreeter implements Greeter {

	@Override
	public String greet(String name) {
		return "Hello, " + name;
	}
}
