package com.study.lesson02;

import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class GreetingService {

	private final List<Greeter> greeters;

	// 생성자가 하나뿐이면 @Autowired 를 생략해도 주입됩니다.
	public GreetingService(List<Greeter> greeters) {
		this.greeters = greeters;
	}

	public List<String> greetAll(String name) {
		return greeters.stream().map(g -> g.greet(name)).toList();
	}
}
