package com.study.lesson02;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

/**
 * TODO 1. 스프링 빈으로 등록하세요. (@Service)
 * TODO 2. 생성자 주입으로 받은 Greeter 들을 필드에 보관하세요. (생성자는 이미 있습니다)
 * TODO 3. greetAll(name) 은 모든 Greeter 의 인사말을 리스트로 돌려줍니다.
 *
 * 힌트: 같은 타입의 빈이 여러 개면 List<타입> 으로 한꺼번에 주입받을 수 있습니다.
 */
@Service
public class GreetingService {
	private final List<Greeter> greeters;
	
	public GreetingService(List<Greeter> greeters) {
		this.greeters = greeters;
	}

	public List<String> greetAll(String name) {
		List<String> greets= new ArrayList<>();
		for (Greeter greeter : greeters){
			greets.add(greeter.greet(name));
		}
		return greets;
		// greeters.stream()
		// .map(greeter -> greeter.greet(name))
		// .toList()
	}
}
