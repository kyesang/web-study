package com.study.lesson02;

import org.springframework.stereotype.Component;

@Component
public class KoreanGreeter implements Greeter {

	@Override
	public String greet(String name) {
		return "안녕하세요, " + name + "님";
	}
}
