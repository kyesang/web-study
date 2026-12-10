package com.study.lesson02;

import org.springframework.stereotype.Component;

/**
 * TODO 1. 스프링 빈으로 등록하세요. (@Component)
 * TODO 2. greet("Kim") -> "안녕하세요, Kim님"
 */

@Component
public class KoreanGreeter implements Greeter {

	@Override
	public String greet(String name) {
		return "안녕하세요, " + name +"님";
	}
}
