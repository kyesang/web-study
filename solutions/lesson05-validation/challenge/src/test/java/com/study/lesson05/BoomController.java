package com.study.lesson05;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/** 테스트 전용: 일부러 예상 못 한 예외를 던져서 catch-all 핸들러를 확인한다. (src/test 에만 존재) */
@RestController
class BoomController {

	@GetMapping("/boom")
	String boom() {
		throw new IllegalStateException("DB password is hunter2");
	}
}
