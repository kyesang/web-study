package com.study.lesson05;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record SignupRequest(
		@NotBlank(message = "이름은 필수입니다")
		@Size(min = 2, max = 10, message = "이름은 2~10자여야 합니다")
		String name,

		@NotBlank(message = "이메일은 필수입니다")
		@Email(message = "이메일 형식이 올바르지 않습니다")
		String email,

		@Min(value = 14, message = "만 14세 이상만 가입할 수 있습니다")
		int age) {
}
