package com.study.lesson05;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record SignupRequest(
		@NotBlank String name,
		@NotBlank @Email String email,
		@Min(14) int age) {
}
