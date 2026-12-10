package com.study.lesson01;

import java.time.LocalDateTime;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

	// lang 을 생략하면 "en" -> 기존 테스트(파라미터 없는 /hello)도 그대로 통과
	@GetMapping("/hello")
	public String hello(@RequestParam(defaultValue = "en") String lang) {
		return "ko".equals(lang) ? "안녕하세요, Spring Boot!" : "Hello, Spring Boot!";
	}

	@GetMapping("/hello/{name}")
	public String helloName(@PathVariable String name) {
		return "Hello, " + name + "!";
	}

	@GetMapping("/time")
	public String time() {
		return LocalDateTime.now().toString();
	}
}
