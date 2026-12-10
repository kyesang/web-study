package com.study.lesson03;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/calc")
public class CalcController {

	@GetMapping("/add")
	public int add(@RequestParam int a, @RequestParam int b) {
		return a + b;
	}

	@GetMapping("/power")
	public int power(@RequestParam int base, @RequestParam(defaultValue = "2") int exp) {
		return (int) Math.pow(base, exp);
	}

	@PostMapping("/multiply")
	public ResultResponse multiply(@RequestBody MultiplyRequest request) {
		return new ResultResponse(request.a() * request.b());
	}

	@GetMapping("/divide")
	public ResponseEntity<ResultResponse> divide(@RequestParam int a, @RequestParam int b) {
		if (b == 0) {
			return ResponseEntity.badRequest().build();
		}
		return ResponseEntity.ok(new ResultResponse(a / b));
	}

	@GetMapping("/hello")
	public String hello(@RequestHeader("X-Name") String name) {
		return "Hi, " + name;
	}
}
