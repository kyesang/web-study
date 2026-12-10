package com.study.lesson05;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

	@PostMapping("/users")
	public ResponseEntity<SignupRequest> signup(@Valid @RequestBody SignupRequest request) {
		return ResponseEntity.status(HttpStatus.CREATED).body(request);
	}

	// id 가 1 이면 "kim", 그 외에는 NotFoundException("User not found: {id}")
	@GetMapping("/users/{id}")
	public String findName(@PathVariable long id) {
		if (id == 1) {
			return "kim";
		}
		throw new NotFoundException("User not found: " + id);
	}
}
